package com.gascan.app;
import android.app.Activity; import android.os.Bundle; import android.webkit.*; import android.content.res.Configuration; import android.graphics.Color;
public class MainActivity extends Activity {
 WebView web;
 boolean dark(){String m=getPreferences(0).getString("theme","system");return m.equals("dark")||(m.equals("system")&&(getResources().getConfiguration().uiMode&48)==32);}
 void bars(){int c=dark()?0xff18181b:Color.WHITE;getWindow().setStatusBarColor(c);getWindow().setNavigationBarColor(c);getWindow().getDecorView().setSystemUiVisibility(dark()?0:8192);}
 public void onCreate(Bundle b){super.onCreate(b);bars();web=new WebView(this);web.setBackgroundColor(dark()?0xff18181b:Color.WHITE);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowFileAccess(false);web.addJavascriptInterface(new Bridge(),"Native");setContentView(web);web.loadUrl("file:///android_asset/index.html");}
 public class Bridge { @JavascriptInterface public void hideKeyboard(){runOnUiThread(()->{android.view.inputmethod.InputMethodManager m=(android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);if(m!=null)m.hideSoftInputFromWindow(web.getWindowToken(),0);});}@JavascriptInterface public String mode(){return getPreferences(0).getString("theme","system");} @JavascriptInterface public boolean darkMode(){return dark();} @JavascriptInterface public void setMode(String m){if(m.equals("system")||m.equals("dark")||m.equals("light")){getPreferences(0).edit().putString("theme",m).apply();runOnUiThread(()->bars());}}}
 @Override public void onConfigurationChanged(Configuration c){super.onConfigurationChanged(c);bars();web.evaluateJavascript("applyTheme()",null);}
}
