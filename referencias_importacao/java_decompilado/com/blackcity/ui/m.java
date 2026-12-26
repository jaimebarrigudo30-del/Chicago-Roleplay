package com.blackcity.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.view.Window;
import bc.a6;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.spi.AbstractComponentTracker;
import ch.qos.logback.core.util.FileSize;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import org.json.JSONObject;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes.dex */
public abstract class m {
    public static boolean A = false;
    public static volatile long B = 0;
    public static final Runnable C = new c();
    public static final Runnable D = new d();
    public static boolean a = false;
    public static Context b = null;
    public static Activity c = null;
    public static Handler d = null;
    public static Handler e = null;
    public static volatile boolean f = true;
    public static volatile long g = 0;
    public static volatile long h = 0;
    public static long i = 0;
    public static long j = 0;
    public static long k = 0;
    public static boolean l = false;
    public static int m = 0;
    public static float n = 0.0f;
    public static float o = 999.0f;
    public static int p = 0;
    public static long q = 0;
    public static int r = -1;
    public static long s = -1;
    public static long t;
    public static long[] u;
    public static long[] v;
    public static long w;
    public static long x;
    public static String y;
    public static boolean z;

    public class a implements InvocationHandler {
        public final /* synthetic */ Window.Callback a;

        public a(Window.Callback callback) {
            this.a = callback;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if ("dispatchTouchEvent".equals(method.getName()) || "dispatchKeyEvent".equals(method.getName()) || "dispatchGenericMotionEvent".equals(method.getName())) {
                long unused = m.g = SystemClock.uptimeMillis();
            }
            try {
                return method.invoke(this.a, objArr);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    public class b implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (activity == m.c) {
                boolean unused = m.f = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity == m.c) {
                boolean unused = m.f = true;
                long unused2 = m.h = SystemClock.uptimeMillis();
                long unused3 = m.s = -1L;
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
        }
    }

    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            long unused = m.h = SystemClock.uptimeMillis();
        }
    }

    public class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                if (m.f) {
                    float fK = m.K();
                    if (fK > 0.0f && fK < 500.0f) {
                        m.x(fK);
                        m.z();
                        if (fK < m.o) {
                            float unused = m.o = fK;
                        }
                    }
                    long j = m.h >= m.B ? 0L : jUptimeMillis - m.B;
                    if (j > m.q) {
                        long unused2 = m.q = j;
                    }
                    if (m.h >= m.B) {
                        long unused3 = m.B = jUptimeMillis;
                        m.d.post(m.C);
                    }
                    m.F(jUptimeMillis, j > 4000 ? "ui" : m.L(jUptimeMillis) ? "jogo" : null);
                } else {
                    long unused4 = m.h = jUptimeMillis;
                    long unused5 = m.x = 0L;
                }
                if (jUptimeMillis >= m.j) {
                    long unused6 = m.j = 45000 + jUptimeMillis;
                    if (m.f && jUptimeMillis >= m.k && !m.l) {
                        m.I(m.N("batida", 0L));
                    }
                    float unused7 = m.n = 0.0f;
                    int unused8 = m.p = 0;
                    float unused9 = m.o = 999.0f;
                    long unused10 = m.q = 0L;
                }
            } catch (Throwable th) {
                Log.w("BCTelem", "vigia: " + th);
            }
            if (m.l) {
                return;
            }
            m.e.postDelayed(this, 1000L);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;
        public final /* synthetic */ JSONObject d;

        public e(String str, Context context, String str2, JSONObject jSONObject) {
            this.a = str;
            this.b = context;
            this.c = str2;
            this.d = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("v", 1);
                jSONObject.put("tipo", this.a);
                int i = 0;
                try {
                    i = this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0).versionCode;
                } catch (Throwable unused) {
                }
                jSONObject.put("app", i);
                jSONObject.put("nick", this.c);
                jSONObject.put("marca", Build.MANUFACTURER);
                jSONObject.put("modelo", Build.MODEL);
                jSONObject.put("android", Build.VERSION.RELEASE);
                jSONObject.put("sdk", Build.VERSION.SDK_INT);
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) this.b.getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                    jSONObject.put("rede", activeNetworkInfo == null ? "nenhuma" : activeNetworkInfo.getType() == 1 ? "wifi" : "dados");
                } catch (Throwable unused2) {
                }
                JSONObject jSONObject2 = this.d;
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, this.d.get(next));
                    }
                }
                m.I(jSONObject);
            } catch (Throwable th) {
                Log.d("BCTelem", "evento: " + th);
            }
        }
    }

    public static void E(long j2) {
        File[] fileArrListFiles;
        if (j2 - i >= 15000 && (fileArrListFiles = new File("/proc/self/task").listFiles()) != null) {
            int i2 = 0;
            if (u == null) {
                u = new long[fileArrListFiles.length];
                v = new long[fileArrListFiles.length];
                while (i2 < fileArrListFiles.length) {
                    try {
                        u[i2] = Long.parseLong(fileArrListFiles[i2].getName());
                        v[i2] = G((int) u[i2]);
                    } catch (Throwable unused) {
                        u[i2] = -1;
                    }
                    i2++;
                }
                w = j2;
                return;
            }
            if (j2 - w < 5000) {
                return;
            }
            int iMyTid = Process.myTid();
            int i3 = -1;
            long j3 = 0;
            while (true) {
                long[] jArr = u;
                if (i2 >= jArr.length) {
                    break;
                }
                long j4 = jArr[i2];
                if (j4 > 0 && j4 != iMyTid && v[i2] >= 0) {
                    long jG = G((int) j4);
                    if (jG >= 0) {
                        String strO = O((int) u[i2]);
                        if (!strO.startsWith("bc-") && !strO.startsWith("Binder") && !strO.contains("Chrome") && !strO.startsWith("RenderThread")) {
                            long j5 = v[i2];
                            if (jG - j5 > j3) {
                                j3 = jG - j5;
                                i3 = (int) u[i2];
                            }
                        }
                    }
                }
                i2++;
            }
            u = null;
            if (i3 <= 0 || j3 < 50) {
                return;
            }
            r = i3;
            s = -1L;
            Log.i("BCTelem", "thread do jogo: " + i3 + " (" + O(i3) + ")");
        }
    }

    public static void F(long j2, String str) {
        if (str == null) {
            long j3 = x;
            if (j3 != 0) {
                long j4 = j2 - j3;
                if (j4 > AbstractComponentTracker.LINGERING_TIMEOUT && !A) {
                    I(N("trava", j4));
                }
                x = 0L;
                return;
            }
            return;
        }
        if (x == 0) {
            x = j2 - 3000;
            y = str;
            z = false;
            A = false;
        }
        long j5 = j2 - x;
        if (!z) {
            z = true;
            I(N("trava", j5));
        } else {
            if (A || j5 <= AbstractComponentTracker.LINGERING_TIMEOUT) {
                return;
            }
            A = true;
            I(N("trava", j5));
        }
    }

    public static long G(int i2) {
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/self/task/" + i2 + "/stat");
            byte[] bArr = new byte[512];
            int i3 = fileInputStream.read(bArr);
            fileInputStream.close();
            String str = new String(bArr, 0, Math.max(0, i3), "US-ASCII");
            String[] strArrSplit = str.substring(str.lastIndexOf(41) + 2).split(Stream.ID_UNKNOWN);
            return Long.parseLong(strArrSplit[11]) + Long.parseLong(strArrSplit[12]);
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static void H(Activity activity) {
        try {
            Window window = activity.getWindow();
            Window.Callback callback = window.getCallback();
            if (callback == null) {
                return;
            }
            window.setCallback((Window.Callback) Proxy.newProxyInstance(Window.Callback.class.getClassLoader(), new Class[]{Window.Callback.class}, new a(callback)));
        } catch (Throwable th) {
            Log.w("BCTelem", "toque: " + th);
        }
    }

    public static void I(JSONObject jSONObject) {
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://blackcity.shop/bctel").openConnection();
            try {
                httpURLConnection2.setConnectTimeout(Level.TRACE_INT);
                httpURLConnection2.setReadTimeout(Level.TRACE_INT);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                httpURLConnection2.setRequestProperty("X-BC", "2763f508f51dae1dd4c3");
                byte[] bytes = jSONObject.toString().getBytes(Key.STRING_CHARSET_NAME);
                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                outputStream.write(bytes);
                outputStream.close();
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode == 429) {
                    k = SystemClock.uptimeMillis() + 90000;
                }
                if (responseCode == 410) {
                    l = true;
                    Log.i("BCTelem", "o servidor desligou a telemetria");
                }
                httpURLConnection2.disconnect();
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    Log.d("BCTelem", "enviar: " + th);
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void J(Context context, String str, JSONObject jSONObject) {
        if (context != null) {
            try {
                if (l) {
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("bc_lancador", 0);
                if (sharedPreferences.getBoolean("telemetria", true)) {
                    new Thread(new e(str, applicationContext, sharedPreferences.getString("nick", ""), jSONObject), "bc-telem-ev").start();
                }
            } catch (Throwable th) {
                Log.d("BCTelem", "evento: " + th);
            }
        }
    }

    public static float K() {
        try {
            return Ajustes.nLer(4);
        } catch (Throwable unused) {
            return -1.0f;
        }
    }

    public static boolean L(long j2) {
        int i2 = r;
        if (i2 < 0) {
            E(j2);
            return false;
        }
        long jG = G(i2);
        if (jG < 0) {
            r = -1;
            u = null;
            return false;
        }
        long j3 = s;
        if (j3 >= 0 && jG == j3) {
            return j2 - t > 3000;
        }
        s = jG;
        t = j2;
        return false;
    }

    public static void M(Activity activity) {
        if (a || activity == null) {
            return;
        }
        try {
            if (activity.getSharedPreferences("bc_lancador", 0).getBoolean("telemetria", true)) {
                a = true;
                c = activity;
                b = activity.getApplicationContext();
                d = new Handler(Looper.getMainLooper());
                try {
                    m = b.getPackageManager().getPackageInfo(b.getPackageName(), 0).versionCode;
                } catch (Throwable unused) {
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                i = jUptimeMillis;
                g = jUptimeMillis;
                h = i;
                j = i + 20000;
                H(activity);
                Q(activity);
                HandlerThread handlerThread = new HandlerThread("bc-telem");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                e = handler;
                handler.postDelayed(D, 5000L);
                Log.i("BCTelem", "telemetria ligada");
            }
        } catch (Throwable th) {
            Log.w("BCTelem", "ligar: " + th);
        }
    }

    public static JSONObject N(String str, long j2) {
        PowerManager powerManager;
        JSONObject jSONObject = new JSONObject();
        try {
            SharedPreferences sharedPreferences = b.getSharedPreferences("bc_lancador", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean[] zArr = new boolean[1];
            jSONObject.put("v", 1);
            jSONObject.put("tipo", str);
            jSONObject.put("app", m);
            jSONObject.put("nick", sharedPreferences.getString("nick", ""));
            jSONObject.put("srv", sharedPreferences.getString("host", "") + ":" + sharedPreferences.getInt("porta", 0));
            jSONObject.put("tela", P(zArr));
            jSONObject.put("aberta", zArr[0]);
            if (p > 0) {
                jSONObject.put("fps", Math.round((n / r2) * 10.0f) / 10.0d);
                jSONObject.put("fps_min", Math.round(o * 10.0f) / 10.0d);
            }
            ActivityManager activityManager = (ActivityManager) b.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            jSONObject.put("mem_livre", memoryInfo.availMem / FileSize.MB_COEFFICIENT);
            jSONObject.put("mem_baixa", memoryInfo.lowMemory);
            Runtime runtime = Runtime.getRuntime();
            jSONObject.put("heap", (runtime.totalMemory() - runtime.freeMemory()) / FileSize.MB_COEFFICIENT);
            jSONObject.put("marca", Build.MANUFACTURER);
            jSONObject.put("modelo", Build.MODEL);
            jSONObject.put("android", Build.VERSION.RELEASE);
            int i2 = Build.VERSION.SDK_INT;
            jSONObject.put("sdk", i2);
            jSONObject.put("bits", Process.is64Bit() ? 64 : 32);
            jSONObject.put("parado", (jUptimeMillis - g) / 1000);
            jSONObject.put("sessao", (jUptimeMillis - i) / 1000);
            jSONObject.put("ui_ms", q);
            if (j2 > 0) {
                jSONObject.put("trava_ms", j2);
                jSONObject.put("trava_onde", y);
            }
            if (i2 >= 29 && (powerManager = (PowerManager) b.getSystemService("power")) != null) {
                jSONObject.put("termico", powerManager.getCurrentThermalStatus());
            }
            BatteryManager batteryManager = (BatteryManager) b.getSystemService("batterymanager");
            if (batteryManager != null) {
                jSONObject.put("bateria", batteryManager.getIntProperty(4));
            }
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) b.getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                jSONObject.put("rede", activeNetworkInfo == null ? "nenhuma" : activeNetworkInfo.getType() == 1 ? "wifi" : "dados");
            } catch (Throwable unused) {
            }
            jSONObject.put("emu", a6.b(b));
            try {
                jSONObject.put("hud", g.C0());
            } catch (Throwable unused2) {
            }
        } catch (Throwable th) {
            Log.w("BCTelem", "montar: " + th);
        }
        return jSONObject;
    }

    public static String O(int i2) {
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/self/task/" + i2 + "/comm");
            byte[] bArr = new byte[64];
            int i3 = fileInputStream.read(bArr);
            fileInputStream.close();
            return new String(bArr, 0, Math.max(0, i3), "US-ASCII").trim();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String P(boolean[] zArr) {
        try {
            Field declaredField = Ponte.class.getDeclaredField("tela");
            declaredField.setAccessible(true);
            Field declaredField2 = Ponte.class.getDeclaredField("aberta");
            declaredField2.setAccessible(true);
            zArr[0] = declaredField2.getBoolean(null);
            Object obj = declaredField.get(null);
            return obj == null ? "" : obj.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void Q(Activity activity) {
        try {
            ((Application) activity.getApplicationContext()).registerActivityLifecycleCallbacks(new b());
        } catch (Throwable th) {
            Log.w("BCTelem", "frente: " + th);
        }
    }

    public static /* synthetic */ float x(float f2) {
        float f3 = n + f2;
        n = f3;
        return f3;
    }

    public static /* synthetic */ int z() {
        int i2 = p;
        p = i2 + 1;
        return i2;
    }
}
