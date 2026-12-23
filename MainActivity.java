package com.phonicsadventure.world;

import android.app.Activity;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Locale;

public class MainActivity extends Activity {
    private WebView webView;
    private TextToSpeech tts;
    private boolean ttsReady = false;
    private String pendingText = null;
    private ToneGenerator toneGenerator;

    private class AndroidSpeech {
        @JavascriptInterface
        public void speak(final String text) {
            runOnUiThread(() -> {
                if (ttsReady && tts != null) {
                    tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "phonics-lesson");
                } else {
                    pendingText = text;
                }
            });
        }
        @JavascriptInterface
        public void effect(final String kind) {
            runOnUiThread(() -> {
                if (toneGenerator == null) toneGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 75);
                int tone = "correct".equals(kind) ? ToneGenerator.TONE_PROP_ACK : ToneGenerator.TONE_PROP_NACK;
                toneGenerator.startTone(tone, 180);
            });
        }
        @JavascriptInterface
        public void stop() {
            runOnUiThread(() -> { if (tts != null) tts.stop(); });
        }
    }

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                int result = tts.setLanguage(Locale.UK);
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    result = tts.setLanguage(Locale.US);
                }
                tts.setSpeechRate(0.82f);
                tts.setPitch(1.08f);
                ttsReady = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED;
                if (ttsReady && pendingText != null) {
                    tts.speak(pendingText, TextToSpeech.QUEUE_FLUSH, null, "phonics-lesson");
                    pendingText = null;
                }
            }
        });

        webView = new WebView(this);
        setContentView(webView);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(true);
        webView.addJavascriptInterface(new AndroidSpeech(), "AndroidSpeech");
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("file:///android_asset/index.html");
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (tts != null) { tts.stop(); tts.shutdown(); }
        if (toneGenerator != null) { toneGenerator.release(); toneGenerator = null; }
        if (webView != null) webView.destroy();
        super.onDestroy();
    }
}
