package com.imperiocity.tools;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class MapaPanel {
    private static Dialog current;
    private static boolean responding;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean handle(final com.sampmobilerp.game.ui.widgets.Dialog dialog, Activity activity, final int i, String str, String str2) {
        boolean z;
        if (i != 9467) {
            z = false;
        } else {
            if ("fechar".equals(str == null ? "" : str.trim()) && str2 != null && str2.startsWith("mapa|")) {
                z = true;
            }
        }
        if (!z) {
            if (current != null) {
                responding = false;
                current.dismiss();
            }
            return false;
        }
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2.substring(5));
            double d = jSONObject.getDouble("px");
            double d2 = jSONObject.getDouble("py");
            if (!Double.isNaN(d) && !Double.isInfinite(d) && !Double.isNaN(d2) && !Double.isInfinite(d2)) {
                if (current != null) {
                    responding = false;
                    current.dismiss();
                }
                if (dialog != null && dialog.isVisible()) {
                    dialog.Hide();
                }
                final Dialog dialog2 = new Dialog(activity, R.style.Theme.Black.NoTitleBar.Fullscreen);
                dialog2.requestWindowFeature(1);
                final WebView webView = new WebView(activity);
                webView.setBackgroundColor(Color.rgb(74, 144, 233));
                webView.getSettings().setJavaScriptEnabled(true);
                webView.getSettings().setAllowFileAccess(true);
                webView.getSettings().setBlockNetworkLoads(true);
                webView.setVerticalScrollBarEnabled(false);
                webView.setHorizontalScrollBarEnabled(false);
                webView.setWebViewClient(new WebViewClient() { // from class: com.imperiocity.tools.MapaPanel.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, String str3) {
                        return true;
                    }
                });
                FrameLayout frameLayout = new FrameLayout(activity);
                frameLayout.addView(webView, new FrameLayout.LayoutParams(-1, -1));
                Button button = new Button(activity);
                button.setText("VOLTAR");
                button.setTextColor(-1);
                button.setAllCaps(false);
                button.setBackgroundColor(-651547341);
                int i2 = (int) ((activity.getResources().getDisplayMetrics().density * 10.0f) + 0.5f);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 51);
                layoutParams.setMargins(i2, i2, 0, 0);
                frameLayout.addView(button, layoutParams);
                button.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.MapaPanel.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        dialog2.dismiss();
                    }
                });
                dialog2.setContentView(frameLayout);
                dialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.imperiocity.tools.MapaPanel.3
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        if (MapaPanel.current == dialog2) {
                            Dialog unused = MapaPanel.current = null;
                        }
                        boolean z2 = MapaPanel.responding;
                        boolean unused2 = MapaPanel.responding = false;
                        try {
                            webView.stopLoading();
                            ((ViewGroup) webView.getParent()).removeView(webView);
                            webView.destroy();
                        } catch (Throwable th) {
                        }
                        if (!z2 || dialog == null) {
                            return;
                        }
                        try {
                            dialog.sendDialogResponse(0, i, -1, new byte[0]);
                        } catch (Throwable th2) {
                        }
                    }
                });
                current = dialog2;
                responding = true;
                Window window = dialog2.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
                    window.setFlags(1792, 1792);
                    window.getDecorView().setSystemUiVisibility(5894);
                    try {
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.getClass().getField("layoutInDisplayCutoutMode").setInt(attributes, 1);
                        window.setAttributes(attributes);
                    } catch (Throwable th) {
                    }
                    try {
                        Window.class.getMethod("setDecorFitsSystemWindows", Boolean.TYPE).invoke(window, false);
                    } catch (Throwable th2) {
                    }
                }
                dialog2.show();
                if (window != null) {
                    window.setLayout(-1, -1);
                    window.setGravity(51);
                    window.getDecorView().setSystemUiVisibility(5894);
                }
                webView.loadUrl("file:///android_asset/imperio_map/index.html?x=" + Double.toString(d) + "&y=" + Double.toString(d2));
                return true;
            }
            return false;
        } catch (Throwable th3) {
            Log.e("ImperioMapa", "Nao foi possivel abrir o mapa", th3);
            if (current != null) {
                responding = false;
                try {
                    current.dismiss();
                } catch (Throwable th4) {
                }
            }
            current = null;
            return false;
        }
    }
}
