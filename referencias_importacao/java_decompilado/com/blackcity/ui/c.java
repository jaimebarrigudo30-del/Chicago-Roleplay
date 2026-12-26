package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.pattern.color.ANSIConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c extends View {
    public static String C;
    public static float D;
    public static float E;
    public static boolean F;
    public static float H;
    public static c j;
    public static c k;
    public static Activity l;
    public static Typeface m;
    public static Typeface n;
    public static Typeface o;
    public static boolean p;
    public static long q;
    public static long r;
    public static long s;
    public static List t;
    public static long u;
    public static long v;
    public static int w;
    public static String x;
    public static String y;
    public static String z;
    public final boolean a;
    public final float b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final RectF g;
    public final Path h;
    public static final Handler i = new Handler(Looper.getMainLooper());
    public static int A = -1;
    public static int B = -1;
    public static final float[] G = new float[8];
    public static final Runnable I = new a();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if ((c.C != null || c.F || (c.r != 0 && jUptimeMillis - c.s < 3200)) && c.j != null) {
                c.j.invalidate();
            }
            if (c.k != null && c.t != null) {
                if (jUptimeMillis > c.v + 400) {
                    List unused = c.t = null;
                    c.k.invalidate();
                } else {
                    c.k.invalidate();
                }
            }
            c.i.postDelayed(this, (c.t != null || (c.r != 0 && jUptimeMillis - c.s < 3200)) ? 33L : 100L);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public b(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            List listX = c.x(this.a);
            if (listX.isEmpty()) {
                List unused = c.t = null;
            } else {
                long jUptimeMillis = SystemClock.uptimeMillis();
                List unused2 = c.t = listX;
                long unused3 = c.u = jUptimeMillis;
                long unused4 = c.v = jUptimeMillis + Math.max(1200, Math.min(this.b, 20000));
                int unused5 = c.w = this.c;
            }
            if (c.k != null) {
                c.k.invalidate();
            }
        }
    }

    public c(Context context, boolean z2) {
        super(context);
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = new Paint(1);
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.g = new RectF();
        this.h = new Path();
        this.a = z2;
        float f = context.getResources().getDisplayMetrics().density;
        this.b = f;
        setFocusable(false);
        setFocusableInTouchMode(false);
        setClickable(false);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setMaskFilter(new BlurMaskFilter(f * 6.0f, BlurMaskFilter.Blur.NORMAL));
        setLayerType(1, null);
    }

    public static boolean B() {
        return j != null;
    }

    public static void C(Activity activity, FrameLayout frameLayout) {
        if (activity == null || j != null) {
            return;
        }
        l = activity;
        try {
            n = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
        } catch (Throwable unused) {
            n = Typeface.DEFAULT_BOLD;
        }
        try {
            m = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-Bold.ttf");
        } catch (Throwable unused2) {
            m = n;
        }
        try {
            o = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-Medium.ttf");
        } catch (Throwable unused3) {
            o = m;
        }
        c cVar = new c(activity, false);
        j = cVar;
        frameLayout.addView(cVar, new FrameLayout.LayoutParams(-1, -1, 51));
        c cVar2 = new c(activity, true);
        k = cVar2;
        try {
            activity.addContentView(cVar2, new ViewGroup.LayoutParams(-1, -1));
        } catch (Throwable th) {
            Log.w("BCUI", "celeste aviso: " + th);
        }
        i.post(I);
    }

    public static String D(int i2) {
        if (i2 >= 1000) {
            return String.format(Locale.ROOT, "%.1f km", Float.valueOf(i2 / 1000.0f)).replace(CoreConstants.DOT, CoreConstants.COMMA_CHAR);
        }
        return i2 + " m";
    }

    public static void E() {
        x = null;
        C = null;
        F = false;
        p = false;
        r = 0L;
        t = null;
        G();
    }

    public static String F(long j2) {
        String strReplace = String.format(Locale.ROOT, "%,d", Long.valueOf(Math.abs(j2))).replace(CoreConstants.COMMA_CHAR, CoreConstants.DOT);
        StringBuilder sb = new StringBuilder();
        sb.append(j2 < 0 ? "- R$ " : "R$ ");
        sb.append(strReplace);
        return sb.toString();
    }

    public static void G() {
        c cVar = j;
        if (cVar != null) {
            cVar.postInvalidate();
        }
        c cVar2 = k;
        if (cVar2 != null) {
            cVar2.postInvalidate();
        }
    }

    public static String I(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.hashCode();
        switch (upperCase) {
            case "GROUP_CONTROL_BWD":
                return "N";
            case "GROUP_CONTROL_FWD":
                return "Y";
            case "VEHICLE_ACCELERATE":
                return "ACELERAR";
            case "VEHICLE_ENTER_EXIT":
                return "ENTRAR";
            case "CONVERSATION_YES":
                return "SIM";
            case "VEHICLE_HORN":
                return "BUZINA";
            case "PED_SPRINT":
                return "CORRER";
            case "CONVERSATION_NO":
                return "NÃO";
            case "PED_JUMPING":
                return "PULAR";
            case "PED_LOCK_TARGET":
                return "MIRAR";
            case "VEHICLE_BRAKE":
                return "FREAR";
            case "VEHICLE_FIREWEAPON":
            case "PED_FIREWEAPON":
                return "ATIRAR";
            default:
                return str.replace('_', ' ');
        }
    }

    public static String J(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) ((Object[]) it.next())[0]);
        }
        return sb.toString().trim();
    }

    public static boolean L(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((String) ((Object[]) it.next())[0]).trim().length() > 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean gameText(byte[] bArr, int i2, int i3) {
        String str;
        if (k == null || bArr == null) {
            return false;
        }
        try {
            str = new String(bArr, "windows-1252");
        } catch (Throwable unused) {
            str = new String(bArr);
        }
        i.post(new b(str, i2, i3));
        return true;
    }

    public static float n() {
        return H;
    }

    public static int o(int i2) {
        return Math.min(255, (i2 & 255) + 40) | (Math.min(255, ((i2 >> 16) & 255) + 40) << 16) | ViewCompat.MEASURED_STATE_MASK | (Math.min(255, ((i2 >> 8) & 255) + 40) << 8);
    }

    public static int p(char c, int i2) {
        char lowerCase = Character.toLowerCase(c);
        if (lowerCase == 'b') {
            return -6300417;
        }
        if (lowerCase == 'l') {
            return -3618601;
        }
        if (lowerCase == 'p') {
            return -3562753;
        }
        if (lowerCase == 'w') {
            return -724502;
        }
        if (lowerCase == 'y') {
            return -14276;
        }
        if (lowerCase == 'g') {
            return -11731078;
        }
        if (lowerCase == 'h') {
            return o(i2);
        }
        if (lowerCase == 'r') {
            return -19366;
        }
        if (lowerCase != 's') {
            return i2;
        }
        return -724502;
    }

    public static void r(JSONObject jSONObject) {
        boolean z2;
        try {
            boolean z3 = true;
            if (jSONObject.has("mi")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mi");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) {
                    x = null;
                } else {
                    x = jSONObjectOptJSONObject.optString("t", "MISSÃO");
                    y = jSONObjectOptJSONObject.optString("c", "");
                    z = jSONObjectOptJSONObject.optString(DateTokenConverter.CONVERTER_KEY, "");
                    A = jSONObjectOptJSONObject.optInt("p", -1);
                    B = jSONObjectOptJSONObject.optInt(ANSIConstants.ESC_END, -1);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (jSONObject.has("bu")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bu");
                if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.has("x")) {
                    C = null;
                } else {
                    C = jSONObjectOptJSONObject2.optString("n", "");
                    D = (float) jSONObjectOptJSONObject2.optDouble("x", 0.0d);
                    E = (float) jSONObjectOptJSONObject2.optDouble("y", 0.0d);
                }
                z2 = true;
            }
            if (jSONObject.has("co")) {
                if (jSONObject.optInt("co", 0) == 0) {
                    z3 = false;
                }
                F = z3;
            } else if (!z2) {
                return;
            }
            G();
        } catch (Throwable th) {
            Log.w("BCUI", "celeste: " + th);
        }
    }

    public static void v(long j2, boolean z2) {
        if (p && z2 && j2 != q) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j3 = j2 - q;
            long j4 = r;
            if (j4 == 0 || jUptimeMillis - s >= 1500 || Long.signum(j4) != Long.signum(j3)) {
                r = j3;
            } else {
                r += j3;
            }
            s = jUptimeMillis;
        }
        q = j2;
        p = true;
        G();
    }

    public static String w() {
        try {
            Activity activity = l;
            return activity == null ? "pt" : activity.getSharedPreferences("bc_idioma", 0).getString("idioma", "pt");
        } catch (Throwable unused) {
            return "pt";
        }
    }

    public static List x(String str) {
        int i2;
        int i3;
        int iIndexOf;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i4 = -724502;
        int i5 = 0;
        while (i5 < length) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == '~') {
                i5++;
                int iIndexOf2 = str.indexOf(126, i5);
                if (iIndexOf2 >= 0) {
                    String strSubstring = str.substring(i5, iIndexOf2);
                    if (!strSubstring.equalsIgnoreCase("k") || (i2 = iIndexOf2 + 1) >= length || str.charAt(i2) != '~' || (iIndexOf = str.indexOf(126, (i3 = iIndexOf2 + 2))) <= 0) {
                        if (strSubstring.length() == 1) {
                            char lowerCase = Character.toLowerCase(strSubstring.charAt(0));
                            if (lowerCase == 'n') {
                                if (sb.length() > 0) {
                                    arrayList2.add(new Object[]{sb.toString(), Integer.valueOf(i4)});
                                    sb.setLength(0);
                                }
                                if (!L(arrayList2)) {
                                    arrayList.add(arrayList2);
                                }
                                arrayList2 = new ArrayList();
                            } else {
                                int iP = p(lowerCase, i4);
                                if (iP != i4 && sb.length() > 0) {
                                    arrayList2.add(new Object[]{sb.toString(), Integer.valueOf(i4)});
                                    sb.setLength(0);
                                }
                                i4 = iP;
                            }
                        }
                        i5 = iIndexOf2 + 1;
                    } else {
                        sb.append(I(str.substring(i3, iIndexOf)));
                        i5 = iIndexOf + 1;
                    }
                }
            } else {
                if (cCharAt == '_') {
                    cCharAt = ' ';
                }
                sb.append(cCharAt);
                i5++;
            }
        }
        if (sb.length() > 0) {
            arrayList2.add(new Object[]{sb.toString(), Integer.valueOf(i4)});
        }
        if (!L(arrayList2)) {
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public static String y(float f, float f2) {
        String strW = w();
        char c = 3;
        char c2 = f2 < 12.0f ? (char) 0 : Math.abs(f) <= 25.0f ? (char) 1 : Math.abs(f) >= 150.0f ? (char) 4 : Math.abs(f) <= 70.0f ? f > 0.0f ? (char) 2 : (char) 3 : f > 0.0f ? (char) 5 : (char) 6;
        String[][] strArr = {new String[]{"você chegou", "em frente", "em frente, à direita", "em frente, à esquerda", "atrás de você", "à direita", "à esquerda"}, new String[]{"llegaste", "adelante", "adelante, a la derecha", "adelante, a la izquierda", "detrás de ti", "a la derecha", "a la izquierda"}, new String[]{"vardın", "ileride", "ileride, sağda", "ileride, solda", "arkanda", "sağda", "solda"}, new String[]{"you arrived", "ahead", "ahead, on the right", "ahead, on the left", "behind you", "on the right", "on the left"}, new String[]{"kamu sampai", "di depan", "di depan, kanan", "di depan, kiri", "di belakangmu", "di kanan", "di kiri"}};
        if ("es".equals(strW)) {
            c = 1;
        } else if ("tr".equals(strW)) {
            c = 2;
        } else if (!"en".equals(strW)) {
            c = "id".equals(strW) ? (char) 4 : (char) 0;
        }
        return strArr[c][c2];
    }

    public final float A(List list, float f, Typeface typeface) {
        Iterator it = list.iterator();
        float fZ = 0.0f;
        while (it.hasNext()) {
            fZ += z((String) ((Object[]) it.next())[0], f, typeface);
        }
        return fZ;
    }

    public final void H(Canvas canvas, float f, float f2, float f3, float f4, int i2) {
        this.h.reset();
        float f5 = -f4;
        this.h.moveTo(0.0f, f5);
        float f6 = 0.7f * f4;
        this.h.lineTo(f4 * 0.62f, f6);
        this.h.lineTo(0.0f, f4 * 0.35f);
        this.h.lineTo(f5 * 0.62f, f6);
        this.h.close();
        canvas.save();
        canvas.translate(f, f2);
        canvas.rotate(f3);
        this.c.setColor(i2);
        canvas.drawPath(this.h, this.c);
        canvas.restore();
    }

    public final void K(Canvas canvas, String str, float f, float f2, float f3, int i2, Typeface typeface, Paint.Align align, boolean z2) {
        this.e.setTypeface(typeface);
        this.e.setTextAlign(align);
        this.e.setTextSize(f3);
        this.e.setColor(i2);
        if (z2) {
            this.e.setShadowLayer(Math.max(1.0f, 0.08f * f3), 0.0f, f3 * 0.05f, -1728053248);
        } else {
            this.e.clearShadowLayer();
        }
        canvas.drawText(str, f, f2 - ((this.e.ascent() + this.e.descent()) / 2.0f), this.e);
    }

    public final void M(Canvas canvas, RectF rectF, float f, int i2, boolean z2) {
        if (z2) {
            this.f.setStrokeWidth(this.b * 3.0f);
            this.f.setColor((16777215 & i2) | 1711276032);
            canvas.drawRoundRect(rectF, f, f, this.f);
        }
        this.c.setColor(-1);
        this.c.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{-652601552, -435484138}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawRoundRect(rectF, f, f, this.c);
        this.c.setShader(null);
        this.d.setStrokeWidth(Math.max(1.2f, this.b * 1.3f));
        this.d.setColor(i2);
        canvas.drawRoundRect(rectF, f, f, this.d);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        try {
            if (this.a) {
                s(canvas, width, height);
            } else {
                u(canvas, width, height);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "celeste desenho: " + th);
        }
    }

    public final String q(String str, float f, float f2, Typeface typeface) {
        if (str == null) {
            return "";
        }
        if (z(str, f2, typeface) <= f) {
            return str;
        }
        while (str.length() > 3) {
            if (z(str + "…", f2, typeface) <= f) {
                break;
            }
            str = str.substring(0, str.length() - 1);
        }
        return str + "…";
    }

    public final void s(Canvas canvas, float f, float f2) {
        List list = t;
        if (list == null || list.isEmpty()) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        float fMin = Math.min(1.0f, (jUptimeMillis - u) / 180.0f);
        float fMin2 = Math.min(fMin, jUptimeMillis > v ? Math.max(0.0f, 1.0f - ((jUptimeMillis - r7) / 300.0f)) : 1.0f);
        if (fMin2 > 0.0f) {
            t(canvas, f, f2, list, fMin2, fMin);
        }
    }

    public final void t(Canvas canvas, float f, float f2, List list, float f3, float f4) {
        float f5;
        int size = list.size();
        char c = 1;
        char c2 = 0;
        int i2 = (size < 2 || J((List) list.get(0)).length() > 30) ? 0 : 1;
        float f6 = (w >= 4 ? 0.028f : 0.032f) * f2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < size) {
            if (!J((List) list.get(i3)).isEmpty()) {
                if (!arrayList.isEmpty()) {
                    arrayList.add(new Object[]{"  ·  ", -1712533888});
                }
                int i4 = (i2 == 0 || i3 != 0) ? i3 == i2 ? -724502 : -3618601 : -2500135;
                for (Object[] objArr : (List) list.get(i3)) {
                    int iIntValue = ((Integer) objArr[c]).intValue();
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = objArr[0];
                    if (iIntValue == -724502) {
                        iIntValue = i4;
                    }
                    objArr2[1] = Integer.valueOf(iIntValue);
                    arrayList.add(objArr2);
                    c = 1;
                }
            }
            i3++;
            c = 1;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        float f7 = 0.62f * f;
        float fA = A(arrayList, f6, m);
        if (fA > f7) {
            f6 *= f7 / fA;
            f5 = f7;
        } else {
            f5 = fA;
        }
        float f8 = f6;
        float f9 = (1.25f * f8) + (0.011f * f2 * 2.0f);
        float f10 = f2 * 0.235f;
        float f11 = (0.03f * f4) + 0.97f;
        canvas.save();
        float f12 = f / 2.0f;
        float f13 = f9 / 2.0f;
        float f14 = f10 + f13;
        canvas.scale(f11, f11, f12, f14);
        int iSaveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, f, f2, Math.round(255.0f * f3));
        float f15 = (f5 + ((0.022f * f2) * 2.0f)) / 2.0f;
        this.g.set(f12 - f15, f10, f12 + f15, f9 + f10);
        M(canvas, this.g, f13, -1276326272, true);
        Iterator it = arrayList.iterator();
        float fZ = f12 - (f5 / 2.0f);
        while (it.hasNext()) {
            Object[] objArr3 = (Object[]) it.next();
            String str = (String) objArr3[c2];
            K(canvas, str, fZ, f14, f8, ((Integer) objArr3[1]).intValue(), m, Paint.Align.LEFT, false);
            fZ += z(str, f8, m);
            c2 = 0;
        }
        canvas.restoreToCount(iSaveLayerAlpha);
        canvas.restore();
    }

    /* JADX WARN: Unreachable blocks removed: 19, instructions: 176 */
    public final void u(Canvas canvas, float f, float f2) {
        SystemClock.uptimeMillis();
        float f3 = f2 * 0.03f;
        float f4 = f - f3;
        float f5 = 0.118f * f2;
        boolean z2 = p;
        if (x != null) {
            float f6 = f2 * 0.62f;
            float f7 = f5 + (0.01f * f2);
            this.g.set(f4 - f6, f7, f4, (((A >= 0 || B >= 0) ? 0.165f : 0.13f) * f2) + f7);
            float f8 = f2 * 0.022f;
            M(canvas, this.g, f8, -1276326272, false);
            RectF rectF = this.g;
            float f9 = f2 * 0.024f;
            float f10 = rectF.left + f9;
            float f11 = rectF.top + f8;
            String upperCase = x.toUpperCase(Locale.ROOT);
            float f12 = f2 * 0.026f;
            float f13 = f2 * 0.04f;
            float f14 = f11 + f13;
            RectF rectF2 = new RectF(f10, f11, z(upperCase, f12, n) + f3 + f10, f14);
            this.c.setColor(-1);
            Paint paint = this.c;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(0.0f, rectF2.top, 0.0f, rectF2.bottom, new int[]{-8054, -1464022}, (float[]) null, tileMode));
            float f15 = f13 * 0.3f;
            canvas.drawRoundRect(rectF2, f15, f15, this.c);
            this.c.setShader(null);
            K(canvas, upperCase, rectF2.centerX(), rectF2.centerY(), f12, -13755136, n, Paint.Align.CENTER, false);
            String str = y;
            if (str != null && !str.isEmpty()) {
                K(canvas, y, rectF2.right + (0.016f * f2), rectF2.centerY(), f3, -2500135, m, Paint.Align.LEFT, false);
            }
            float f16 = f2 * 0.036f;
            float f17 = f2 * 0.034f;
            K(canvas, q(z, f6 - (f2 * 0.05f), f16, m), f10, f14 + f17, f16, -724502, m, Paint.Align.LEFT, true);
            int i2 = A;
            if (i2 >= 0 || B >= 0) {
                RectF rectF3 = this.g;
                float f18 = rectF3.bottom - f3;
                float f19 = f2 * 0.012f;
                float f20 = rectF3.right - (f2 * (B < 0 ? 0.024f : 0.13f));
                if (i2 >= 0) {
                    float f21 = f19 / 2.0f;
                    RectF rectF4 = new RectF(f10, f18 - f21, f20, f18 + f21);
                    this.c.setColor(872415231);
                    canvas.drawRoundRect(rectF4, f21, f21, this.c);
                    rectF4.right = f10 + (((f20 - f10) * Math.max(0, Math.min(100, A))) / 100.0f);
                    this.c.setColor(-1);
                    this.c.setShader(new LinearGradient(f10, 0.0f, f20, 0.0f, new int[]{-14276, -6496}, (float[]) null, tileMode));
                    canvas.drawRoundRect(rectF4, f21, f21, this.c);
                    this.c.setShader(null);
                }
                int i3 = B;
                if (i3 >= 0) {
                    K(canvas, D(i3), this.g.right - f9, f18, f17, -2500135, n, Paint.Align.RIGHT, false);
                }
            }
            f5 = this.g.bottom;
        }
        H = f5 + (f2 * 0.012f);
        boolean z3 = (C != null || F) && Minimapa.Z(G);
        float f22 = 0.8f * f2;
        if (C != null && z3) {
            float f23 = D;
            float[] fArr = G;
            float f24 = f23 - fArr[0];
            float f25 = E - fArr[1];
            float fSqrt = (float) Math.sqrt((f24 * f24) + (f25 * f25));
            float degrees = ((float) Math.toDegrees(Math.atan2(f24, f25))) + fArr[4];
            while (degrees > 180.0f) {
                degrees -= 360.0f;
            }
            float f26 = degrees;
            while (f26 < -180.0f) {
                f26 += 360.0f;
            }
            float f27 = f2 * 0.075f;
            float f28 = f2 * 0.6f;
            float f29 = f / 2.0f;
            float f30 = f28 / 2.0f;
            this.g.set(f29 - f30, f22 - f27, f29 + f30, f22);
            M(canvas, this.g, f27 / 2.0f, -856895872, false);
            RectF rectF5 = this.g;
            float f31 = rectF5.left + (0.55f * f27);
            float fCenterY = rectF5.centerY();
            float f32 = f27 * 0.36f;
            this.c.setColor(788514876);
            canvas.drawCircle(f31, fCenterY, f32, this.c);
            this.d.setColor(-2500135);
            this.d.setStrokeWidth(Math.max(1.2f, this.b * 1.2f));
            canvas.drawCircle(f31, fCenterY, f32, this.d);
            H(canvas, f31, fCenterY, f26, f32 * 0.72f, -14276);
            float f33 = f2 * 0.032f;
            String strQ = q(C.toUpperCase(Locale.ROOT), f28 * 0.48f, f33, n);
            float f34 = f31 + f32 + (0.018f * f2);
            Typeface typeface = n;
            Paint.Align align = Paint.Align.LEFT;
            K(canvas, strQ, f34, fCenterY - (0.17f * f27), f33, -724502, typeface, align, true);
            K(canvas, y(f26, fSqrt), f34, fCenterY + (0.2f * f27), f2 * 0.023f, -3618601, o, align, false);
            K(canvas, D(Math.round(fSqrt)), this.g.right - (f27 * 0.4f), fCenterY, f2 * 0.042f, -2500135, n, Paint.Align.RIGHT, true);
            f22 = this.g.bottom + (0.008f * f2);
        }
        if (F && z3) {
            Locale locale = Locale.ROOT;
            float[] fArr2 = G;
            String str2 = String.format(locale, "X %.0f   ·   Y %.0f   ·   Z %.0f", Float.valueOf(fArr2[0]), Float.valueOf(fArr2[1]), Float.valueOf(fArr2[2]));
            float f35 = 0.04f * f2;
            float f36 = f2 * 0.024f;
            float f37 = f / 2.0f;
            float fZ = (z(str2, f36, m) + (f35 * 1.2f)) / 2.0f;
            this.g.set(f37 - fZ, f22, f37 + fZ, f22 + f35);
            M(canvas, this.g, f35 / 2.0f, -2131964288, false);
            K(canvas, str2, this.g.centerX(), this.g.centerY(), f36, -1973776, m, Paint.Align.CENTER, false);
        }
    }

    public final float z(String str, float f, Typeface typeface) {
        this.e.setTypeface(typeface);
        this.e.setTextSize(f);
        return this.e.measureText(str);
    }
}
