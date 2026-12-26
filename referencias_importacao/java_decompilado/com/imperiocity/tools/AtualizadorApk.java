package com.imperiocity.tools;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.webkit.ProxyConfig;
import ch.qos.logback.core.util.FileSize;
import com.bumptech.glide.load.Key;
import com.downloader.Constants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.UByte;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class AtualizadorApk {
    public static final String CERT_SHA256 = "245390195f6551bff9c4ad8f603379302d9f7761b1174af3c4a3087a483af180";
    public static final String PACOTE_OFICIAL = "com.imperio.city";
    private static final String PREFS = "imperio_atualizador_apk";
    private static final String TAG = "ICAtualizadorApk";
    private static volatile boolean verificadoNestaSessao = false;
    private static volatile boolean baixando = false;
    private static volatile File apkPendentePermissao = null;
    private static final Handler UI = new Handler(Looper.getMainLooper());

    /* renamed from: com.imperiocity.tools.AtualizadorApk$6, reason: invalid class name */
    class AnonymousClass6 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ ProgressBar val$barra;
        final /* synthetic */ TextView val$btnBaixar;
        final /* synthetic */ TextView val$btnDepois;
        final /* synthetic */ InfoVersao val$info;
        final /* synthetic */ TextView val$statusTxt;

        AnonymousClass6(Activity activity, InfoVersao infoVersao, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3) {
            this.val$activity = activity;
            this.val$info = infoVersao;
            this.val$barra = progressBar;
            this.val$statusTxt = textView;
            this.val$btnBaixar = textView2;
            this.val$btnDepois = textView3;
        }

        /* JADX WARN: Removed duplicated region for block: B:71:0x0144  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            byte[] bArr;
            File file = null;
            try {
                File externalFilesDir = this.val$activity.getExternalFilesDir(null);
                if (externalFilesDir == null) {
                    try {
                        externalFilesDir = this.val$activity.getCacheDir();
                    } catch (Throwable th) {
                        th = th;
                        Log.e(AtualizadorApk.TAG, "Erro ao baixar atualizacao", th);
                        if (file != null) {
                            file.delete();
                        }
                        AtualizadorApk.UI.post(new Runnable() { // from class: com.imperiocity.tools.AtualizadorApk.6.3
                            @Override // java.lang.Runnable
                            public void run() {
                                boolean unused = AtualizadorApk.baixando = false;
                                AnonymousClass6.this.val$barra.setVisibility(8);
                                AnonymousClass6.this.val$statusTxt.setText("Falha: " + (th.getMessage() != null ? th.getMessage() : "erro de rede"));
                                AnonymousClass6.this.val$btnBaixar.setAlpha(1.0f);
                                AnonymousClass6.this.val$btnBaixar.setText("TENTAR NOVAMENTE");
                                if (AnonymousClass6.this.val$info.obrigatoria) {
                                    return;
                                }
                                AnonymousClass6.this.val$btnDepois.setVisibility(0);
                            }
                        });
                    }
                }
                File file2 = new File(externalFilesDir, "atualizacao");
                if (!file2.isDirectory()) {
                    file2.mkdirs();
                }
                File file3 = new File(file2, "IMPERIO_CITY_UPDATE.apk.tmp");
                try {
                    final File file4 = new File(file2, "IMPERIO_CITY_OFICIAL.apk");
                    HttpURLConnection httpURLConnectionAbrirConexaoComRedirect = AtualizadorApk.abrirConexaoComRedirect(this.val$info.apkUrl, 15000);
                    final long contentLengthLong = httpURLConnectionAbrirConexaoComRedirect.getContentLengthLong();
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnectionAbrirConexaoComRedirect.getInputStream(), 131072);
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    try {
                        byte[] bArr2 = new byte[65536];
                        long j = 0;
                        long j2 = 0;
                        while (true) {
                            int i = bufferedInputStream.read(bArr2);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr2, 0, i);
                            messageDigest.update(bArr2, 0, i);
                            final long j3 = j + i;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - j2 >= 120) {
                                bArr = bArr2;
                                AtualizadorApk.UI.post(new Runnable() { // from class: com.imperiocity.tools.AtualizadorApk.6.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (contentLengthLong <= 0) {
                                            AnonymousClass6.this.val$statusTxt.setText(String.format(Locale.US, "Baixando APK oficial... %.1f MB", Double.valueOf(j3 / 1048576.0d)));
                                            return;
                                        }
                                        AnonymousClass6.this.val$barra.setIndeterminate(false);
                                        int i2 = (int) ((j3 * 100) / contentLengthLong);
                                        AnonymousClass6.this.val$barra.setProgress(i2);
                                        AnonymousClass6.this.val$statusTxt.setText(String.format(Locale.US, "Baixando APK oficial... %d%% (%.1f / %.1f MB)", Integer.valueOf(i2), Double.valueOf(j3 / 1048576.0d), Double.valueOf(contentLengthLong / 1048576.0d)));
                                    }
                                });
                                j2 = jCurrentTimeMillis;
                            } else {
                                bArr = bArr2;
                            }
                            j = j3;
                            bArr2 = bArr;
                        }
                        fileOutputStream.flush();
                        fileOutputStream.getFD().sync();
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                        }
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th3) {
                        }
                        if (file3.length() < FileSize.MB_COEFFICIENT) {
                            throw new IllegalStateException("Arquivo APK incompleto ou invalido");
                        }
                        String strBytesParaHex = AtualizadorApk.bytesParaHex(messageDigest.digest());
                        if (this.val$info.sha256 != null && this.val$info.sha256.length() == 64 && !this.val$info.sha256.equalsIgnoreCase(strBytesParaHex)) {
                            throw new SecurityException("Integridade SHA-256 do APK nao confere");
                        }
                        if (!AtualizadorApk.validarAssinaturaOriginal(this.val$activity, file3)) {
                            throw new SecurityException("Assinatura digital invalida: este nao e o APK oficial do IMPERIO CITY");
                        }
                        if (file4.exists()) {
                            file4.delete();
                        }
                        if (!file3.renameTo(file4)) {
                            throw new IllegalStateException("Nao foi possivel preparar o instalador");
                        }
                        AtualizadorApk.UI.post(new Runnable() { // from class: com.imperiocity.tools.AtualizadorApk.6.2
                            @Override // java.lang.Runnable
                            public void run() {
                                boolean unused = AtualizadorApk.baixando = false;
                                AnonymousClass6.this.val$barra.setIndeterminate(false);
                                AnonymousClass6.this.val$barra.setProgress(100);
                                AnonymousClass6.this.val$statusTxt.setText("APK oficial verificado! Abrindo instalador...");
                                AnonymousClass6.this.val$btnBaixar.setAlpha(1.0f);
                                AnonymousClass6.this.val$btnBaixar.setText("INSTALAR ATUALIZAÇÃO");
                                AnonymousClass6.this.val$btnBaixar.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.AtualizadorApk.6.2.1
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) {
                                        AtualizadorApk.dispararInstalacaoComPermissao(AnonymousClass6.this.val$activity, file4, AnonymousClass6.this.val$statusTxt);
                                    }
                                });
                                AtualizadorApk.dispararInstalacaoComPermissao(AnonymousClass6.this.val$activity, file4, AnonymousClass6.this.val$statusTxt);
                            }
                        });
                    } finally {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    file = file3;
                    Log.e(AtualizadorApk.TAG, "Erro ao baixar atualizacao", th);
                    if (file != null) {
                    }
                    AtualizadorApk.UI.post(new Runnable() { // from class: com.imperiocity.tools.AtualizadorApk.6.3
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean unused = AtualizadorApk.baixando = false;
                            AnonymousClass6.this.val$barra.setVisibility(8);
                            AnonymousClass6.this.val$statusTxt.setText("Falha: " + (th.getMessage() != null ? th.getMessage() : "erro de rede"));
                            AnonymousClass6.this.val$btnBaixar.setAlpha(1.0f);
                            AnonymousClass6.this.val$btnBaixar.setText("TENTAR NOVAMENTE");
                            if (AnonymousClass6.this.val$info.obrigatoria) {
                                return;
                            }
                            AnonymousClass6.this.val$btnDepois.setVisibility(0);
                        }
                    });
                }
            } catch (Throwable th5) {
                th = th5;
                file = null;
            }
        }
    }

    public static final class InfoVersao {
        public final String apkUrl;
        public final int codigo;
        public final String manifestUrl;
        public final String mensagem;
        public final String nome;
        public final boolean obrigatoria;
        public final String sha256;
        public final String titulo;

        public InfoVersao(int i, String str, String str2, String str3, String str4, String str5, boolean z, String str6) {
            this.codigo = i;
            this.nome = str;
            this.titulo = str2;
            this.mensagem = str3;
            this.apkUrl = str4;
            this.sha256 = str5;
            this.obrigatoria = z;
            this.manifestUrl = str6;
        }
    }

    private AtualizadorApk() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HttpURLConnection abrirConexaoComRedirect(String str, int i) throws Exception {
        for (int i2 = 0; i2 < 8; i2++) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.setRequestProperty(Constants.USER_AGENT, "ImperioCityUpdater/2.57");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                if (responseCode >= 200 && responseCode < 300) {
                    return httpURLConnection;
                }
                httpURLConnection.disconnect();
                throw new IllegalStateException("HTTP " + responseCode);
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            if (headerField == null || headerField.isEmpty()) {
                throw new IllegalStateException("Redirect vazio");
            }
            str = new URL(new URL(str), headerField).toString();
        }
        throw new IllegalStateException("Muitos redirecionamentos");
    }

    public static void aoFocar(Activity activity) {
        File file;
        if (activity == null || (file = apkPendentePermissao) == null || !file.isFile()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26 || activity.getPackageManager().canRequestPackageInstalls()) {
            apkPendentePermissao = null;
            instalarApkVerificado(activity, file);
        }
    }

    private static byte[] baixarBytes(String str, int i, int i2) throws Exception {
        HttpURLConnection httpURLConnectionAbrirConexaoComRedirect = abrirConexaoComRedirect(str, i);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnectionAbrirConexaoComRedirect.getInputStream(), 16384);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            do {
                int i3 = bufferedInputStream.read(bArr);
                if (i3 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            } while (byteArrayOutputStream.size() <= i2);
            throw new IllegalStateException("Manifesto excedeu limite");
        } finally {
            try {
                bufferedInputStream.close();
            } catch (Throwable th) {
            }
            httpURLConnectionAbrirConexaoComRedirect.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String bytesParaHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
        }
        return sb.toString();
    }

    public static void checarComandoServidor(final Activity activity, String str) {
        int iIndexOf;
        if (activity == null || str == null || (iIndexOf = str.indexOf("§IC§apk|")) < 0) {
            return;
        }
        try {
            String[] strArrSplit = str.substring(iIndexOf + 8).trim().split("\\|", -1);
            if (strArrSplit.length < 3) {
                return;
            }
            int i = Integer.parseInt(strArrSplit[0].trim());
            String strTrim = strArrSplit[1].trim();
            String strTrim2 = strArrSplit[2].trim();
            boolean z = strArrSplit.length > 3 && "1".equals(strArrSplit[3].trim());
            String strTrim3 = strArrSplit.length > 4 ? strArrSplit[4].trim() : "";
            if (i <= obterCodigoInstalado(activity) || !strTrim2.startsWith(ProxyConfig.MATCH_HTTP)) {
                return;
            }
            final InfoVersao infoVersao = new InfoVersao(i, strTrim.isEmpty() ? String.valueOf(i) : strTrim, "NOVA ATUALIZAÇÃO DISPONÍVEL!", "Uma nova versão oficial do IMPÉRIO CITY (" + strTrim + ") foi lançada! Clique abaixo para baixar e instalar automaticamente.", strTrim2, strTrim3, z, "");
            UI.post(new Runnable() { // from class: com.imperiocity.tools.AtualizadorApk.2
                @Override // java.lang.Runnable
                public void run() {
                    AtualizadorApk.mostrarAviso(activity, infoVersao);
                }
            });
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dispararInstalacaoComPermissao(Activity activity, File file, TextView textView) {
        if (Build.VERSION.SDK_INT >= 26 && !activity.getPackageManager().canRequestPackageInstalls()) {
            apkPendentePermissao = file;
            if (textView != null) {
                textView.setText("Autorize 'Instalar apps desconhecidos' na tela a seguir e volte para concluir automaticamente.");
            }
            try {
                Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + activity.getPackageName()));
                intent.addFlags(268435456);
                activity.startActivity(intent);
                return;
            } catch (Throwable th) {
            }
        }
        instalarApkVerificado(activity, file);
    }

    private static int dp(Context context, int i) {
        return Math.round(i * context.getResources().getDisplayMetrics().density);
    }

    public static void iniciar(final Activity activity) {
        if (activity == null || verificadoNestaSessao) {
            return;
        }
        verificadoNestaSessao = true;
        new Thread(new Runnable() { // from class: com.imperiocity.tools.AtualizadorApk.1
            @Override // java.lang.Runnable
            public void run() {
                AtualizadorApk.verificarEmSegundoPlano(activity);
            }
        }, "IC-CheckUpdate").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void iniciarDownloadEInstalacao(Activity activity, InfoVersao infoVersao, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3) {
        baixando = true;
        progressBar.setVisibility(0);
        progressBar.setIndeterminate(true);
        textView.setVisibility(0);
        textView.setText("Conectando ao servidor oficial...");
        textView2.setAlpha(0.6f);
        textView2.setText("BAIXANDO ATUALIZAÇÃO...");
        textView3.setVisibility(8);
        new Thread(new AnonymousClass6(activity, infoVersao, progressBar, textView, textView2, textView3), "IC-DownloadApk").start();
    }

    private static void instalarApkVerificado(Activity activity, File file) {
        try {
            Uri uriForFile = FileProvider.getUriForFile(activity, activity.getPackageName() + ".provider", file);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
            intent.addFlags(268435457);
            activity.startActivity(intent);
        } catch (Throwable th) {
            Log.e(TAG, "Falha ao abrir instalador do pacote", th);
        }
    }

    private static String lerTextoCurto(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1 || byteArrayOutputStream.size() >= 4096) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                String strTrim = new String(byteArrayOutputStream.toByteArray(), Key.STRING_CHARSET_NAME).trim();
                try {
                    fileInputStream.close();
                } catch (Throwable th) {
                }
                return strTrim;
            } finally {
            }
        } catch (Throwable th2) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void mostrarAviso(final Activity activity, final InfoVersao infoVersao) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(!infoVersao.obrigatoria);
        dialog.setCanceledOnTouchOutside(false);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        int iDp = dp(activity, 22);
        linearLayout.setPadding(iDp, iDp, iDp, iDp);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#0E131B"));
        gradientDrawable.setCornerRadius(dp(activity, 18));
        gradientDrawable.setStroke(dp(activity, 2), Color.parseColor("#F5C249"));
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(activity);
        textView.setText("ATUALIZAÇÃO OFICIAL • IMPÉRIO CITY");
        textView.setTextColor(Color.parseColor("#F5C249"));
        textView.setTextSize(2, 11.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(activity);
        textView2.setText(infoVersao.titulo);
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 19.0f);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(activity, 8);
        linearLayout.addView(textView2, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText("Sua versão: v" + obterNomeInstalado(activity) + "   →   Nova versão: v" + infoVersao.nome);
        textView3.setTextColor(Color.parseColor("#3DDC84"));
        textView3.setTextSize(2, 13.0f);
        textView3.setTypeface(Typeface.DEFAULT_BOLD);
        textView3.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(activity, 6);
        linearLayout.addView(textView3, layoutParams2);
        TextView textView4 = new TextView(activity);
        textView4.setText(infoVersao.mensagem);
        textView4.setTextColor(Color.parseColor("#CFD8E3"));
        textView4.setTextSize(2, 14.0f);
        textView4.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dp(activity, 12);
        linearLayout.addView(textView4, layoutParams3);
        final ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
        progressBar.setMax(100);
        progressBar.setProgress(0);
        progressBar.setVisibility(8);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, dp(activity, 10));
        layoutParams4.topMargin = dp(activity, 16);
        linearLayout.addView(progressBar, layoutParams4);
        final TextView textView5 = new TextView(activity);
        textView5.setTextColor(Color.parseColor("#F5C249"));
        textView5.setTextSize(2, 12.0f);
        textView5.setGravity(17);
        textView5.setVisibility(8);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = dp(activity, 6);
        linearLayout.addView(textView5, layoutParams5);
        final TextView textView6 = new TextView(activity);
        textView6.setText("BAIXAR E INSTALAR AGORA");
        textView6.setTextColor(Color.parseColor("#0B0E14"));
        textView6.setTextSize(2, 14.0f);
        textView6.setTypeface(Typeface.DEFAULT_BOLD);
        textView6.setGravity(17);
        textView6.setPadding(dp(activity, 16), dp(activity, 13), dp(activity, 16), dp(activity, 13));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#F5C249"), Color.parseColor("#FF9F1C")});
        gradientDrawable2.setCornerRadius(dp(activity, 12));
        textView6.setBackground(gradientDrawable2);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = dp(activity, 18);
        linearLayout.addView(textView6, layoutParams6);
        final TextView textView7 = new TextView(activity);
        if (!infoVersao.obrigatoria) {
            textView7.setText("ATUALIZAR DEPOIS");
            textView7.setTextColor(Color.parseColor("#9AA6B8"));
            textView7.setTextSize(2, 12.0f);
            textView7.setGravity(17);
            textView7.setPadding(dp(activity, 10), dp(activity, 10), dp(activity, 10), dp(activity, 4));
            textView7.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.AtualizadorApk.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (AtualizadorApk.baixando) {
                        return;
                    }
                    dialog.dismiss();
                }
            });
            linearLayout.addView(textView7);
        }
        textView6.setOnClickListener(new View.OnClickListener() { // from class: com.imperiocity.tools.AtualizadorApk.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AtualizadorApk.baixando) {
                    return;
                }
                AtualizadorApk.iniciarDownloadEInstalacao(activity, infoVersao, progressBar, textView5, textView6, textView7);
            }
        });
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(dp(activity, 400), -2, 17));
        dialog.setContentView(frameLayout);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().setLayout(-2, -2);
        }
        dialog.show();
    }

    public static int obterCodigoInstalado(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? (int) packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Throwable th) {
            return 269;
        }
    }

    public static String obterNomeInstalado(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return packageInfo.versionName != null ? packageInfo.versionName : "2.57";
        } catch (Throwable th) {
            return "2.57";
        }
    }

    private static List<String> obterUrlsManifesto(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                File file = new File(externalFilesDir, "SAMP/atualizacao_apk_url.txt");
                if (file.isFile()) {
                    String strLerTextoCurto = lerTextoCurto(file);
                    if (strLerTextoCurto.startsWith(ProxyConfig.MATCH_HTTP)) {
                        arrayList.add(strLerTextoCurto);
                    }
                }
            }
        } catch (Throwable th) {
        }
        try {
            String string = context.getSharedPreferences(PREFS, 0).getString("manifest_url", "");
            if (string != null && string.startsWith(ProxyConfig.MATCH_HTTP) && !arrayList.contains(string)) {
                arrayList.add(string);
            }
        } catch (Throwable th2) {
        }
        String[] strArr = {"https://dl.dropboxusercontent.com/scl/fi/pefftek3c1jevirepsbjn/versao.json?rlkey=t7kzjgt1ve6bb3dk9wl3ybrzf&dl=1", "https://dl.dropboxusercontent.com/scl/fi/pefftek3c1jevirepsbjn/versao.json?rlkey=t7kzjgt1ve6bb3dk9wl3ybrzf&dl=1", "https://dl.dropboxusercontent.com/scl/fi/pefftek3c1jevirepsbjn/versao.json?rlkey=t7kzjgt1ve6bb3dk9wl3ybrzf&dl=1", "https://dl.dropboxusercontent.com/scl/fi/pefftek3c1jevirepsbjn/versao.json?rlkey=t7kzjgt1ve6bb3dk9wl3ybrzf&dl=1", "https://dl.dropboxusercontent.com/scl/fi/pefftek3c1jevirepsbjn/versao.json?rlkey=t7kzjgt1ve6bb3dk9wl3ybrzf&dl=1"};
        for (int i = 0; i < 5; i++) {
            String str = strArr[i];
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static InfoVersao parsearManifesto(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("versao_codigo", jSONObject.optInt("versionCode", -1));
            if (iOptInt <= 0) {
                return null;
            }
            String strOptString = jSONObject.optString("versao_nome", jSONObject.optString("versionName", String.valueOf(iOptInt)));
            String strOptString2 = jSONObject.optString("titulo", "NOVA ATUALIZAÇÃO DISPONÍVEL!");
            String strOptString3 = jSONObject.optString("mensagem", "Uma nova versão oficial do IMPÉRIO CITY (BETA) está disponível! Toque em Baixar e Instalar para atualizar automaticamente mantendo sua conta e seus dados.");
            String strTrim = jSONObject.optString("apk_url", jSONObject.optString("url", "")).trim();
            return new InfoVersao(iOptInt, strOptString, strOptString2, strOptString3, (strTrim.isEmpty() || strTrim.startsWith(ProxyConfig.MATCH_HTTP) || str2 == null || !str2.startsWith(ProxyConfig.MATCH_HTTP)) ? strTrim : new URL(new URL(str2), strTrim).toString(), jSONObject.optString("sha256", "").trim().toLowerCase(Locale.US), jSONObject.optBoolean("obrigatoria", false), jSONObject.optString("manifest_url", "").trim());
        } catch (Throwable th) {
            return null;
        }
    }

    public static boolean validarAssinaturaOriginal(Context context, File file) {
        Signature[] apkContentsSigners;
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), Build.VERSION.SDK_INT >= 28 ? 134217728 : 64);
            if (packageArchiveInfo != null && PACOTE_OFICIAL.equals(packageArchiveInfo.packageName)) {
                if (Build.VERSION.SDK_INT < 28 || packageArchiveInfo.signingInfo == null) {
                    apkContentsSigners = null;
                } else {
                    SigningInfo signingInfo = packageArchiveInfo.signingInfo;
                    apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                }
                if ((apkContentsSigners == null || apkContentsSigners.length == 0) && packageArchiveInfo.signatures != null) {
                    apkContentsSigners = packageArchiveInfo.signatures;
                }
                if (apkContentsSigners != null && apkContentsSigners.length != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    for (Signature signature : apkContentsSigners) {
                        if (signature != null) {
                            String strBytesParaHex = bytesParaHex(messageDigest.digest(signature.toByteArray()));
                            messageDigest.reset();
                            if (CERT_SHA256.equalsIgnoreCase(strBytesParaHex)) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            Log.e(TAG, "Erro ao validar certificado do APK", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void verificarEmSegundoPlano(final Activity activity) {
        final InfoVersao infoVersao;
        int iObterCodigoInstalado = obterCodigoInstalado(activity);
        for (String str : obterUrlsManifesto(activity)) {
            try {
                byte[] bArrBaixarBytes = baixarBytes(str + (str.contains("?") ? "&" : "?") + "t=" + (System.currentTimeMillis() / 60000), 4500, 65536);
                if (bArrBaixarBytes != null && bArrBaixarBytes.length >= 10 && (infoVersao = parsearManifesto(new String(bArrBaixarBytes, Key.STRING_CHARSET_NAME), str)) != null) {
                    if (infoVersao.manifestUrl != null && infoVersao.manifestUrl.startsWith(ProxyConfig.MATCH_HTTP)) {
                        try {
                            activity.getSharedPreferences(PREFS, 0).edit().putString("manifest_url", infoVersao.manifestUrl).apply();
                        } catch (Throwable th) {
                        }
                    }
                    if (infoVersao.codigo <= iObterCodigoInstalado || infoVersao.apkUrl == null || !infoVersao.apkUrl.startsWith(ProxyConfig.MATCH_HTTP)) {
                        return;
                    }
                    UI.post(new Runnable() { // from class: com.imperiocity.tools.AtualizadorApk.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (activity.isFinishing() || activity.isDestroyed()) {
                                return;
                            }
                            AtualizadorApk.mostrarAviso(activity, infoVersao);
                        }
                    });
                    return;
                }
            } catch (Throwable th2) {
            }
        }
    }
}
