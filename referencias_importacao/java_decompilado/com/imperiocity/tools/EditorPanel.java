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
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.sampmobilerp.game.SAMP;

/* loaded from: classes12.dex */
public final class EditorPanel {
    private static final int COUNT = 7158;
    private static final int DIALOG = 9493;
    private static Dialog current;
    private static boolean responding;

    public static final class NativeActions {
        private final Activity activity;
        private final com.sampmobilerp.game.ui.widgets.Dialog bridge;
        private final String deleted;
        private final Dialog panel;

        NativeActions(Activity activity, Dialog dialog, com.sampmobilerp.game.ui.widgets.Dialog dialog2, String str) {
            this.activity = activity;
            this.panel = dialog;
            this.bridge = dialog2;
            this.deleted = str;
        }

        private void send(final int i, final String str) {
            if (i < 0 || i >= EditorPanel.COUNT) {
                return;
            }
            this.activity.runOnUiThread(new Runnable() { // from class: com.imperiocity.tools.EditorPanel.NativeActions.1
                @Override // java.lang.Runnable
                public void run() {
                    if (EditorPanel.current == NativeActions.this.panel && NativeActions.this.panel.isShowing()) {
                        try {
                            boolean unused = EditorPanel.responding = false;
                            if (NativeActions.this.bridge != null) {
                                NativeActions.this.bridge.sendDialogResponse(0, EditorPanel.DIALOG, -1, new byte[0]);
                            }
                            NativeActions.this.panel.dismiss();
                            SAMP samp = (SAMP) NativeActions.this.activity;
                            if (samp.ui != null) {
                                samp.ui._chatSend(str + i);
                            }
                        } catch (Throwable th) {
                            Log.e("ImperioEditor", "Nao foi possivel enviar acao", th);
                        }
                    }
                }
            });
        }

        @JavascriptInterface
        public String deleted() {
            return this.deleted;
        }

        @JavascriptInterface
        public void remove(int i) {
            send(i, "/edmap_delete ");
        }

        @JavascriptInterface
        public void restore(int i) {
            send(i, "/restaurar ");
        }

        @JavascriptInterface
        public void teleport(int i) {
            send(i, "/edmap_tp ");
        }
    }

    public static boolean handle(final com.sampmobilerp.game.ui.widgets.Dialog dialog, Activity activity, final int i, String str, String str2) {
        if (!(i == DIALOG && "IMPERIO_EDITOR_MAPA".equals(str) && str2 != null && str2.startsWith("editor_mapa|2|"))) {
            if (current != null) {
                responding = false;
                current.dismiss();
            }
            return false;
        }
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        String strSubstring = str2.substring("editor_mapa|2|".length());
        if (strSubstring.length() > 1500 || !strSubstring.matches("\\[(?:[0-9]{1,4}(?:,[0-9]{1,4})*)?\\]")) {
            return false;
        }
        try {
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
            webView.setBackgroundColor(Color.rgb(17, 24, 32));
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setAllowFileAccess(true);
            webView.getSettings().setBlockNetworkLoads(true);
            webView.setWebViewClient(new WebViewClient() { // from class: com.imperiocity.tools.EditorPanel.1
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, String str3) {
                    return true;
                }
            });
            webView.addJavascriptInterface(new NativeActions(activity, dialog2, dialog, strSubstring), "EditorNative");
            FrameLayout frameLayout = new FrameLayout(activity);
            frameLayout.addView(webView, new FrameLayout.LayoutParams(-1, -1));
            Button button = new Button(activity);
            button.setText("VOLTAR");
            button.setTextColor(-1);
            button.setAllCaps(false);
            button.setBackgroundColor(-651547341);
            int i2 = (int) ((activity.getResources().getDisplayMetrics().density * 10.0f) + 0.5f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 53);
            layoutParams.setMargins(0, i2, i2, 0);
            frameLayout.addView(button, layoutParams);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.EditorPanel.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dialog2.dismiss();
                }
            });
            dialog2.setContentView(frameLayout);
            dialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.imperiocity.tools.EditorPanel.3
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (EditorPanel.current == dialog2) {
                        Dialog unused = EditorPanel.current = null;
                    }
                    boolean z = EditorPanel.responding;
                    boolean unused2 = EditorPanel.responding = false;
                    try {
                        webView.stopLoading();
                        ((ViewGroup) webView.getParent()).removeView(webView);
                        webView.destroy();
                    } catch (Throwable th) {
                    }
                    if (!z || dialog == null) {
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
            webView.loadUrl("file:///android_asset/imperio_editor/index.html");
            return true;
        } catch (Throwable th3) {
            Log.e("ImperioEditor", "Falha ao abrir editor", th3);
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
