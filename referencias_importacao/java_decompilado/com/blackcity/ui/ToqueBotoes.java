package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.view.ActionMode;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;

/* loaded from: classes.dex */
abstract class ToqueBotoes {
    public static Activity a = null;
    public static c b = null;
    public static boolean c = false;
    public static boolean d = false;
    public static boolean e = false;
    public static boolean f = false;
    public static boolean g = false;
    public static int h = 0;
    public static float i = 1.0f;
    public static int k = 0;
    public static float l = 1.0f;
    public static float m = 1.0f;
    public static long t;
    public static int v;
    public static int w;
    public static final float[] j = new float[226];
    public static final float[] n = new float[192];
    public static final boolean[] o = new boolean[192];
    public static final boolean[] p = new boolean[192];
    public static final float[] q = new float[192];
    public static final float[] r = new float[192];
    public static final float[] s = new float[192];
    public static final int[] u = new int[16];
    public static final Choreographer.FrameCallback x = new a();

    public class a implements Choreographer.FrameCallback {
        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            if (ToqueBotoes.e) {
                try {
                    ToqueBotoes.l(j / 1000000);
                } catch (Throwable th) {
                    Log.w("BCUI", "linha dos botões: " + th);
                }
                if (ToqueBotoes.e) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        }
    }

    public class b implements Window.Callback {
        public final /* synthetic */ Window.Callback a;

        public b(Window.Callback callback) {
            this.a = callback;
        }

        @Override // android.view.Window.Callback
        public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
            return this.a.dispatchGenericMotionEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.a.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return this.a.dispatchKeyShortcutEvent(keyEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            try {
                ToqueBotoes.m(motionEvent);
            } catch (Throwable unused) {
            }
            return this.a.dispatchTouchEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
            return this.a.dispatchTrackballEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public void onActionModeFinished(ActionMode actionMode) {
            this.a.onActionModeFinished(actionMode);
        }

        @Override // android.view.Window.Callback
        public void onActionModeStarted(ActionMode actionMode) {
            this.a.onActionModeStarted(actionMode);
        }

        @Override // android.view.Window.Callback
        public void onAttachedToWindow() {
            this.a.onAttachedToWindow();
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            this.a.onContentChanged();
        }

        @Override // android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            return this.a.onCreatePanelMenu(i, menu);
        }

        @Override // android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return this.a.onCreatePanelView(i);
        }

        @Override // android.view.Window.Callback
        public void onDetachedFromWindow() {
            this.a.onDetachedFromWindow();
        }

        @Override // android.view.Window.Callback
        public boolean onMenuItemSelected(int i, MenuItem menuItem) {
            return this.a.onMenuItemSelected(i, menuItem);
        }

        @Override // android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            return this.a.onMenuOpened(i, menu);
        }

        @Override // android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            this.a.onPanelClosed(i, menu);
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            return this.a.onPreparePanel(i, view, menu);
        }

        @Override // android.view.Window.Callback
        public boolean onSearchRequested() {
            return this.a.onSearchRequested();
        }

        @Override // android.view.Window.Callback
        public boolean onSearchRequested(SearchEvent searchEvent) {
            return this.a.onSearchRequested(searchEvent);
        }

        @Override // android.view.Window.Callback
        public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
            this.a.onWindowAttributesChanged(layoutParams);
        }

        @Override // android.view.Window.Callback
        public void onWindowFocusChanged(boolean z) {
            this.a.onWindowFocusChanged(z);
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return this.a.onWindowStartingActionMode(callback);
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return this.a.onWindowStartingActionMode(callback, i);
        }
    }

    public static final class c extends View {
        public final Paint a;
        public final Paint b;
        public final Paint c;
        public final Paint d;

        public c(Context context) {
            super(context);
            Paint paint = new Paint(1);
            this.a = paint;
            Paint paint2 = new Paint(1);
            this.b = paint2;
            Paint paint3 = new Paint(1);
            this.c = paint3;
            Paint paint4 = new Paint(1);
            this.d = paint4;
            setFocusable(false);
            setFocusableInTouchMode(false);
            setClickable(false);
            setWillNotDraw(false);
            Paint[] paintArr = {paint, paint2, paint3, paint4};
            float[] fArr = {6.0f, 3.4f, 1.9f, 0.7f};
            int[] iArr = {-2500135, -2500135, -2500135, -3120};
            for (int i = 0; i < 4; i++) {
                paintArr[i].setStyle(Paint.Style.STROKE);
                paintArr[i].setStrokeWidth(Math.max(1.0f, fArr[i] * ToqueBotoes.i));
                paintArr[i].setColor(iArr[i]);
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            for (int i = 0; i < 192; i++) {
                float f = ToqueBotoes.n[i];
                if (f > 0.0f) {
                    float f2 = f * f * (3.0f - (f * 2.0f));
                    float f3 = ToqueBotoes.s[i] * 0.84f * (((1.0f - f2) * 0.1f) + 1.0f);
                    float f4 = ToqueBotoes.q[i];
                    float f5 = ToqueBotoes.r[i];
                    this.a.setAlpha((int) (34.0f * f2));
                    this.b.setAlpha((int) (72.0f * f2));
                    this.c.setAlpha((int) (255.0f * f2));
                    this.d.setAlpha((int) (f2 * 150.0f));
                    canvas.drawCircle(f4, f5, f3, this.a);
                    canvas.drawCircle(f4, f5, f3, this.b);
                    canvas.drawCircle(f4, f5, f3, this.c);
                    canvas.drawCircle(f4, f5, f3 - (ToqueBotoes.i * 0.5f), this.d);
                }
            }
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return false;
        }
    }

    public static int i(float f2, float f3) {
        int i2 = -1;
        float f4 = Float.MAX_VALUE;
        for (int i3 = 0; i3 < 192; i3++) {
            if (p[i3]) {
                float f5 = f2 - q[i3];
                float f6 = f3 - r[i3];
                float f7 = (f5 * f5) + (f6 * f6);
                float f8 = s[i3] * 1.12f;
                if (f7 <= f8 * f8 && f7 < f4) {
                    i2 = i3;
                    f4 = f7;
                }
            }
        }
        return i2;
    }

    public static void j(Activity activity) {
        if (c || activity == null) {
            return;
        }
        try {
            a = activity;
            i = activity.getResources().getDisplayMetrics().density;
            for (int i2 = 0; i2 < 16; i2++) {
                u[i2] = -1;
            }
            c cVar = new c(activity);
            b = cVar;
            cVar.setVisibility(8);
            activity.addContentView(b, new ViewGroup.LayoutParams(-1, -1));
            c = true;
            h = 0;
            try {
                if (HudEditor.T(activity)) {
                    h = nIniciar();
                }
            } catch (Throwable th) {
                Log.w("BCUI", "linha dos botões sem a ponte nativa: " + th);
            }
            int i3 = h;
            if ((i3 & 1) == 0) {
                Log.w("BCUI", "linha dos botões desligada (a ponte não lê os widgets do GTA)");
            } else if ((i3 & 2) == 0) {
                k();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("linha neon dos botões pronta (bits ");
            sb.append(h);
            sb.append(g ? ", observando o toque)" : ", lendo o jogo)");
            Log.i("BCUI", sb.toString());
        } catch (Throwable th2) {
            Log.e("BCUI", "a linha dos botões não ligou", th2);
        }
    }

    public static void k() {
        try {
            Window window = a.getWindow();
            Window.Callback callback = window.getCallback();
            if (callback == null) {
                return;
            }
            window.setCallback(new b(callback));
            g = true;
        } catch (Throwable th) {
            Log.w("BCUI", "linha dos botões: não deu pra observar o toque: " + th);
        }
    }

    public static void l(long j2) {
        int iNLer;
        float fMax = t == 0 ? 16.0f : Math.max(0.0f, Math.min(100.0f, j2 - r0));
        t = j2;
        try {
            iNLer = nLer(j);
        } catch (Throwable unused) {
            iNLer = 0;
        }
        k = iNLer;
        int width = b.getWidth();
        int height = b.getHeight();
        if (iNLer > 0) {
            float[] fArr = j;
            float f2 = fArr[0];
            if (f2 > 0.0f) {
                float f3 = fArr[1];
                if (f3 > 0.0f && width > 0 && height > 0) {
                    l = width / f2;
                    m = height / f3;
                }
            }
        }
        boolean z = (h & 2) != 0;
        for (int i2 = 0; i2 < 192; i2++) {
            p[i2] = false;
        }
        for (int i3 = 0; i3 < iNLer; i3++) {
            int i4 = i3 * 7;
            float[] fArr2 = j;
            int i5 = (int) fArr2[i4 + 2];
            if (i5 >= 0 && i5 < 192) {
                float f4 = fArr2[i4 + 3];
                float f5 = l;
                float f6 = f4 * f5;
                float f7 = fArr2[i4 + 4];
                float f8 = m;
                float f9 = fArr2[i4 + 5] * f5;
                float f10 = fArr2[i4 + 6] * f8;
                q[i5] = (f6 + f9) * 0.5f;
                r[i5] = ((f7 * f8) + f10) * 0.5f;
                s[i5] = Math.max(1.0f, (f9 - f6) * 0.5f);
                p[i5] = true;
                if (z) {
                    o[i5] = fArr2[i4 + 8] != 0.0f;
                }
            }
        }
        int i6 = 0;
        for (int i7 = 0; i7 < 192; i7++) {
            if (!p[i7]) {
                boolean[] zArr = o;
                if (zArr[i7]) {
                    zArr[i7] = false;
                }
            }
            float[] fArr3 = n;
            float fMax2 = fArr3[i7];
            if (o[i7]) {
                fMax2 = Math.min(1.0f, fMax2 + (fMax / 80.0f));
            } else if (fMax2 > 0.0f) {
                fMax2 = Math.max(0.0f, fMax2 - (fMax / 250.0f));
            }
            fArr3[i7] = fMax2;
            if (fMax2 > 0.0f) {
                i6++;
            }
        }
        if (i6 > 0 || f) {
            f = i6 > 0;
            b.invalidate();
        }
    }

    public static void m(MotionEvent motionEvent) {
        int[] iArr;
        int i2;
        int[] iArr2;
        int i3;
        if (!d || b == null) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int[] iArr3 = new int[2];
            b.getLocationInWindow(iArr3);
            v = iArr3[0];
            w = iArr3[1];
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    for (int i4 = 0; i4 < motionEvent.getPointerCount(); i4++) {
                        int pointerId = motionEvent.getPointerId(i4);
                        if (pointerId >= 0 && pointerId < 16 && (i3 = (iArr2 = u)[pointerId]) >= 0) {
                            float x2 = (motionEvent.getX(i4) - v) - q[i3];
                            float y = (motionEvent.getY(i4) - w) - r[i3];
                            float f2 = s[i3] * 1.35f;
                            if ((x2 * x2) + (y * y) > f2 * f2) {
                                o[i3] = false;
                                iArr2[pointerId] = -1;
                            }
                        }
                    }
                    return;
                }
                if (actionMasked == 3) {
                    for (int i5 = 0; i5 < 16; i5++) {
                        int[] iArr4 = u;
                        int i6 = iArr4[i5];
                        if (i6 >= 0) {
                            o[i6] = false;
                        }
                        iArr4[i5] = -1;
                    }
                    return;
                }
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return;
                    }
                }
            }
            int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (pointerId2 < 0 || pointerId2 >= 16 || (i2 = (iArr = u)[pointerId2]) < 0) {
                return;
            }
            o[i2] = false;
            iArr[pointerId2] = -1;
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId3 = motionEvent.getPointerId(actionIndex);
        if (pointerId3 < 0 || pointerId3 >= 16) {
            return;
        }
        int i7 = i(motionEvent.getX(actionIndex) - v, motionEvent.getY(actionIndex) - w);
        u[pointerId3] = i7;
        if (i7 >= 0) {
            o[i7] = true;
        }
    }

    public static void n(boolean z) {
        if (!c || (h & 1) == 0 || z == d) {
            return;
        }
        d = z;
        if (z) {
            b.setVisibility(0);
            t = 0L;
            if (e) {
                return;
            }
            e = true;
            Choreographer.getInstance().postFrameCallback(x);
            return;
        }
        e = false;
        try {
            Choreographer.getInstance().removeFrameCallback(x);
        } catch (Throwable unused) {
        }
        for (int i2 = 0; i2 < 192; i2++) {
            n[i2] = 0.0f;
            o[i2] = false;
        }
        for (int i3 = 0; i3 < 16; i3++) {
            u[i3] = -1;
        }
        b.setVisibility(8);
    }

    public static native int nIniciar();

    public static native int nLer(float[] fArr);
}
