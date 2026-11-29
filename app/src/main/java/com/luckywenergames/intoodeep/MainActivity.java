package com.luckywenergames.intoodeep;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
public class MainActivity extends Activity {
 private WebView web;
 private void immersive(){getWindow().getDecorView().setSystemUiVisibility(5894);}
 @Override public void onCreate(Bundle b){super.onCreate(b);immersive();web=new WebView(this);web.setBackgroundColor(0xffedf0f1);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowFileAccess(true);web.getSettings().setAllowContentAccess(false);web.getSettings().setMediaPlaybackRequiresUserGesture(true);web.getSettings().setBlockNetworkLoads(true);web.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}});setContentView(web);web.loadUrl("file:///android_asset/index.html");}
 @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);if(focus)immersive();}
 @Override protected void onPause(){super.onPause();web.onPause();web.pauseTimers();}
 @Override protected void onResume(){super.onResume();if(web!=null){web.onResume();web.resumeTimers();immersive();}}
 @Override public void onBackPressed(){web.evaluateJavascript("if(typeof menu==='function' && phase==='menu')menu('home');else if(typeof active!=='undefined' && active && confirm('Return home? Current run will end.'))menu('home');",null);}
 @Override protected void onDestroy(){web.destroy();super.onDestroy();}
}
