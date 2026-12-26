package com.imperiocity.tools;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Log;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CacheSegundoPlano extends Service {
    private static final String CHANNEL = "imperio_cache_download_v1";
    private static final int NOTIFICATION = 30402;
    private static final String TAG = "ImperioCacheFundo";
    private static volatile CacheSegundoPlano active;
    private static boolean lifecycleRegistered;
    private static int percent;
    private static boolean resumed;
    private static long sequence;
    private static int status;
    private final Runnable check = new Runnable() { // from class: com.imperiocity.tools.CacheSegundoPlano.2
        @Override // java.lang.Runnable
        public void run() {
            if (CacheSegundoPlano.active != CacheSegundoPlano.this) {
                return;
            }
            try {
                if (CacheInstaller.estaOcupado()) {
                    CacheSegundoPlano.MAIN.postDelayed(this, 1000L);
                } else {
                    CacheSegundoPlano.this.finalizar();
                }
            } catch (Throwable th) {
                Log.e(CacheSegundoPlano.TAG, "Falha acompanhando instalador", th);
                CacheSegundoPlano.this.finalizar();
            }
        }
    };
    private PowerManager.WakeLock wake;
    private static final Object LOCK = new Object();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static WeakReference<Activity> screen = new WeakReference<>(null);
    private static WeakReference<WebView> web = new WeakReference<>(null);
    private static String message = "Preparando download...";
    private static final Application.ActivityLifecycleCallbacks LIFECYCLE = new Application.ActivityLifecycleCallbacks() { // from class: com.imperiocity.tools.CacheSegundoPlano.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            synchronized (CacheSegundoPlano.LOCK) {
                if (CacheSegundoPlano.screen.get() == activity) {
                    boolean unused = CacheSegundoPlano.resumed = false;
                    CacheSegundoPlano.screen.clear();
                    CacheSegundoPlano.web.clear();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            synchronized (CacheSegundoPlano.LOCK) {
                if (CacheSegundoPlano.screen.get() == activity) {
                    boolean unused = CacheSegundoPlano.resumed = false;
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            synchronized (CacheSegundoPlano.LOCK) {
                if (CacheSegundoPlano.screen.get() != activity) {
                    return;
                }
                boolean unused = CacheSegundoPlano.resumed = true;
                CacheSegundoPlano.enviarTela();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            synchronized (CacheSegundoPlano.LOCK) {
                if (CacheSegundoPlano.screen.get() == activity) {
                    boolean unused = CacheSegundoPlano.resumed = false;
                }
            }
        }
    };

    public static void anexar(Activity activity, WebView webView) {
        try {
            registrar(activity, webView, false);
            enviarTela();
        } catch (Throwable th) {
            Log.e(TAG, "Tela nao anexada", th);
        }
    }

    public static void atualizar(Activity activity, WebView webView, int i, String str, int i2) {
        try {
            synchronized (LOCK) {
                percent = Math.max(0, Math.min(100, i));
                if (str == null) {
                    str = "Preparando cache...";
                }
                message = str;
                status = i2;
                sequence++;
            }
            enviarTela();
            MAIN.post(new Runnable() { // from class: com.imperiocity.tools.CacheSegundoPlano$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CacheSegundoPlano.lambda$atualizar$1();
                }
            });
        } catch (Throwable th) {
            Log.e(TAG, "Falha ao atualizar progresso", th);
        }
    }

    private Notification criarNotificacao() {
        int i;
        int i2;
        String str;
        PendingIntent activity;
        synchronized (LOCK) {
            i = percent;
            i2 = status;
            str = message;
        }
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(603979776);
            activity = PendingIntent.getActivity(this, 0, launchIntentForPackage, 201326592);
        } else {
            activity = null;
        }
        Notification.Builder contentIntent = new Notification.Builder(this, CHANNEL).setSmallIcon(R.drawable.stat_sys_download).setContentTitle("IMPÉRIO CITY — cache").setContentText(str).setOnlyAlertOnce(true).setOngoing(i2 == 0).setCategory("progress").setContentIntent(activity);
        if (i2 == 0) {
            contentIntent.setProgress(100, i, false);
        } else {
            contentIntent.setProgress(0, 0, false);
        }
        return contentIntent.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void enviarTela() {
        final long j;
        synchronized (LOCK) {
            j = sequence;
        }
        MAIN.post(new Runnable() { // from class: com.imperiocity.tools.CacheSegundoPlano$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CacheSegundoPlano.lambda$enviarTela$2(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finalizar() {
        try {
            MAIN.removeCallbacks(this.check);
            synchronized (LOCK) {
                if (status == 0) {
                    status = -1;
                    message = "Download interrompido. Abra o jogo para continuar.";
                    sequence++;
                }
            }
            enviarTela();
            notificar();
            if (this.wake != null && this.wake.isHeld()) {
                this.wake.release();
            }
            this.wake = null;
            stopForeground(false);
            stopSelf();
        } catch (Throwable th) {
            Log.e(TAG, "Falha encerrando serviço", th);
            stopSelf();
        }
    }

    public static void iniciar(Activity activity) {
        try {
            activity.startForegroundService(new Intent(activity, (Class<?>) CacheSegundoPlano.class));
        } catch (Throwable th) {
            Log.e(TAG, "Servico em segundo plano nao iniciado; instalador continua normal", th);
        }
    }

    static /* synthetic */ void lambda$atualizar$1() {
        CacheSegundoPlano cacheSegundoPlano = active;
        if (cacheSegundoPlano != null) {
            cacheSegundoPlano.notificar();
        }
    }

    static /* synthetic */ void lambda$enviarTela$2(long j) {
        synchronized (LOCK) {
            if (resumed && j == sequence) {
                Activity activity = screen.get();
                WebView webView = web.get();
                int i = percent;
                int i2 = status;
                String str = message;
                if (activity == null || webView == null || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                try {
                    webView.loadUrl("javascript:window.bcCacheProgresso&&window.bcCacheProgresso(" + i + "," + JSONObject.quote(str) + "," + i2 + ")");
                } catch (Throwable th) {
                    Log.e(TAG, "Falha ao mostrar progresso", th);
                }
            }
        }
    }

    static /* synthetic */ void lambda$pedirNotificacoes$0(Activity activity) {
        try {
            if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 || activity.getPreferences(0).getBoolean("ic_pediu_notificacao_cache", false)) {
                return;
            }
            activity.getPreferences(0).edit().putBoolean("ic_pediu_notificacao_cache", true).apply();
            activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, NOTIFICATION);
        } catch (Throwable th) {
            Log.e(TAG, "Nao foi possivel solicitar notificacao", th);
        }
    }

    private void notificar() {
        try {
            ((NotificationManager) getSystemService("notification")).notify(NOTIFICATION, criarNotificacao());
        } catch (Throwable th) {
            Log.e(TAG, "Falha notificacao", th);
        }
    }

    private static void pedirNotificacoes(final Activity activity) {
        if (activity == null || Build.VERSION.SDK_INT < 33) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.imperiocity.tools.CacheSegundoPlano$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CacheSegundoPlano.lambda$pedirNotificacoes$0(activity);
            }
        });
    }

    public static void preparar(Activity activity, WebView webView) {
        try {
            registrar(activity, webView, true);
            pedirNotificacoes(activity);
        } catch (Throwable th) {
            Log.e(TAG, "Tela nao registrada", th);
        }
    }

    private static void registrar(Activity activity, WebView webView, boolean z) {
        if (activity == null || webView == null) {
            return;
        }
        Application application = activity.getApplication();
        synchronized (LOCK) {
            if (!lifecycleRegistered) {
                application.registerActivityLifecycleCallbacks(LIFECYCLE);
                lifecycleRegistered = true;
            }
            screen = new WeakReference<>(activity);
            web = new WeakReference<>(webView);
            resumed = activity.hasWindowFocus();
            if (z) {
                percent = 0;
                status = 0;
                message = "Preparando download...";
                sequence++;
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        active = this;
        try {
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel(CHANNEL, "Download do cache", 2));
            startForeground(NOTIFICATION, criarNotificacao());
            PowerManager powerManager = (PowerManager) getSystemService("power");
            if (powerManager != null) {
                this.wake = powerManager.newWakeLock(1, "imperiocity:cache");
                this.wake.setReferenceCounted(false);
                this.wake.acquire(21600000L);
            }
        } catch (Throwable th) {
            Log.e(TAG, "Falha iniciando serviço", th);
            stopSelf();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        MAIN.removeCallbacks(this.check);
        if (active == this) {
            active = null;
        }
        try {
            if (this.wake != null && this.wake.isHeld()) {
                this.wake.release();
            }
        } catch (Throwable th) {
            Log.e(TAG, "WakeLock", th);
        }
        this.wake = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        MAIN.postDelayed(this.check, 1000L);
        return 2;
    }
}
