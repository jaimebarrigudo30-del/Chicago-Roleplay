package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.load.Key;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
abstract class HudEditor {
    public static JSONObject B;
    public static float[][] C;
    public static float[] D;
    public static j F;
    public static boolean G;
    public static float[] H;
    public static k I;
    public static boolean J;
    public static float[] K;
    public static boolean L;
    public static boolean b;
    public static boolean c;
    public static Activity d;
    public static FrameLayout e;
    public static FrameLayout f;
    public static TextView g;
    public static TextView h;
    public static TextView i;
    public static TextView j;
    public static final String[] k;
    public static final TextView[] m;
    public static boolean p;
    public static String r;
    public static SeekBar t;
    public static SeekBar u;
    public static LinearLayout v;
    public static i x;
    public static int y;
    public static final String[][] a = {new String[]{"WIDGET_POSITION_TARGETING_AND_ATTACK", "ATACAR / MIRAR", "punch", "0"}, new String[]{"WIDGET_POSITION_BUTTON_SPRINT_AND_SWIM", "CORRER", "sprint", "0"}, new String[]{"WIDGET_POSITION_ENTER_CAR", "ENTRAR NO CARRO", "hud_car", "0"}, new String[]{"WIDGET_POSITION_SWAP_WEAPONS", "TROCAR ARMA", "hud_swapgun", "0"}, new String[]{"WIDGET_POSITION_VC_SHOOT", "TIRO", "shoot", "0"}, new String[]{"WIDGET_POSITION_CAM_TOGGLE", "CÂMERA", "cam-toggle", "0"}, new String[]{"WIDGET_POSITION_ACCELERATE", "ACELERAR", "accelerate", "1"}, new String[]{"WIDGET_POSITION_BRAKE", "FREIO", "brake", "1"}, new String[]{"WIDGET_POSITION_HANDBRAKE_AND_AIR_SHOOT", "FREIO DE MÃO", "handbrake", "1"}, new String[]{"WIDGET_POSITION_HORN", "BUZINA", "horn", "1"}, new String[]{"WIDGET_POSITION_VEHICLE_STEER_LEFT", "ESQUERDA", "hud_left", "1"}, new String[]{"WIDGET_POSITION_VEHICLE_STEER_RIGHT", "DIREITA", "hud_right", "1"}, new String[]{"WIDGET_POSITION_CAR_SHOOT", "TIRO DO CARRO", "shoot", "1"}, new String[]{"WIDGET_POSITION_VEHICLE_SHOOT_LEFT", "TIRO ESQUERDA", "leftshoot", "1"}, new String[]{"WIDGET_POSITION_VEHICLE_SHOOT_RIGHT", "TIRO DIREITA", "shoot", "1"}, new String[]{"WIDGET_POSITION_CAM_TOGGLE", "CÂMERA", "cam-toggle", "1"}};
    public static final String[] l = {null, null, "moto", "heli", "barco"};
    public static JSONObject n = new JSONObject();
    public static String o = "{}";
    public static final HashMap q = new HashMap();
    public static int s = -99;
    public static final ArrayList w = new ArrayList();
    public static float z = 1.0f;
    public static Typeface A = Typeface.DEFAULT_BOLD;
    public static final float[] E = new float[160];

    public class a extends FrameLayout {
        public final ScaleGestureDetector a;
        public float b;
        public float c;
        public float d;
        public float e;
        public boolean f;
        public final /* synthetic */ Activity g;

        /* renamed from: com.blackcity.ui.HudEditor$a$a, reason: collision with other inner class name */
        public class C0012a extends ScaleGestureDetector.SimpleOnScaleGestureListener {
            public C0012a() {
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                if (HudEditor.G) {
                    float[] fArrX = Armas.x();
                    Armas.s(fArrX[0], fArrX[1], fArrX[2] * scaleGestureDetector.getScaleFactor(), fArrX[3]);
                    HudEditor.A();
                    if (HudEditor.F != null) {
                        HudEditor.F.invalidate();
                    }
                } else if (HudEditor.J) {
                    float[] fArrK = com.blackcity.ui.d.k();
                    com.blackcity.ui.d.i(fArrK[0], fArrK[1], fArrK[2] * scaleGestureDetector.getScaleFactor(), fArrK[3]);
                    HudEditor.A();
                    if (HudEditor.I != null) {
                        HudEditor.I.invalidate();
                    }
                } else if (HudEditor.x != null) {
                    HudEditor.x.h(HudEditor.x.e * scaleGestureDetector.getScaleFactor());
                }
                return true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Activity activity) {
            super(context);
            this.g = activity;
            this.a = new ScaleGestureDetector(activity, new C0012a());
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            this.a.onTouchEvent(motionEvent);
            if (this.a.isInProgress()) {
                this.f = false;
                return true;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                i iVarW = HudEditor.w(motionEvent.getX(), motionEvent.getY());
                if (iVarW == null && HudEditor.F != null && HudEditor.F.a(motionEvent.getX(), motionEvent.getY())) {
                    HudEditor.Y();
                    this.f = true;
                    this.d = motionEvent.getX();
                    this.e = motionEvent.getY();
                    return true;
                }
                if (iVarW == null && HudEditor.I != null && HudEditor.I.a(motionEvent.getX(), motionEvent.getY())) {
                    HudEditor.Z();
                    this.f = true;
                    this.d = motionEvent.getX();
                    this.e = motionEvent.getY();
                    return true;
                }
                HudEditor.X(iVarW);
                this.f = iVarW != null;
                if (iVarW != null) {
                    this.b = motionEvent.getX() - iVarW.b();
                    this.c = motionEvent.getY() - iVarW.c();
                }
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f && HudEditor.G && motionEvent.getPointerCount() == 1 && getWidth() > 0 && getHeight() > 0) {
                        float[] fArrX = Armas.x();
                        Armas.s(fArrX[0] - ((motionEvent.getX() - this.d) / getWidth()), fArrX[1] - ((motionEvent.getY() - this.e) / getHeight()), fArrX[2], fArrX[3]);
                        this.d = motionEvent.getX();
                        this.e = motionEvent.getY();
                        if (HudEditor.F != null) {
                            HudEditor.F.invalidate();
                        }
                    } else if (this.f && HudEditor.J && motionEvent.getPointerCount() == 1 && getHeight() > 0) {
                        float[] fArrK = com.blackcity.ui.d.k();
                        com.blackcity.ui.d.i(fArrK[0] - ((motionEvent.getX() - this.d) / getHeight()), fArrK[1] + ((motionEvent.getY() - this.e) / getHeight()), fArrK[2], fArrK[3]);
                        this.d = motionEvent.getX();
                        this.e = motionEvent.getY();
                        if (HudEditor.I != null) {
                            HudEditor.I.invalidate();
                        }
                    } else if (this.f && HudEditor.x != null && motionEvent.getPointerCount() == 1) {
                        HudEditor.x.f(motionEvent.getX() - this.b, motionEvent.getY() - this.c);
                    }
                    return true;
                }
                if (actionMasked != 3) {
                    return true;
                }
            }
            this.f = false;
            return true;
        }
    }

    public class b implements View.OnLayoutChangeListener {
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                return;
            }
            Iterator it = HudEditor.w.iterator();
            while (it.hasNext()) {
                ((i) it.next()).a();
            }
        }
    }

    public class c implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HudEditor.V();
        }
    }

    public class d implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HudEditor.D();
        }
    }

    public class e implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HudEditor.W();
        }
    }

    public class f implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z && HudEditor.G) {
                float[] fArrX = Armas.x();
                Armas.s(fArrX[0], fArrX[1], (i / 100.0f) + 0.6f, fArrX[3]);
                HudEditor.A();
                if (HudEditor.F != null) {
                    HudEditor.F.invalidate();
                    return;
                }
                return;
            }
            if (!z || !HudEditor.J) {
                if (!z || HudEditor.x == null) {
                    return;
                }
                HudEditor.x.h(((i * 55.0f) / 100.0f) + 9.0f);
                return;
            }
            float[] fArrK = com.blackcity.ui.d.k();
            com.blackcity.ui.d.i(fArrK[0], fArrK[1], (i / 100.0f) + 0.6f, fArrK[3]);
            HudEditor.A();
            if (HudEditor.I != null) {
                HudEditor.I.invalidate();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public class g implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z && HudEditor.G) {
                float[] fArrX = Armas.x();
                Armas.s(fArrX[0], fArrX[1], fArrX[2], ((i * 0.85f) / 100.0f) + 0.15f);
                HudEditor.A();
            } else if (z && HudEditor.J) {
                float[] fArrK = com.blackcity.ui.d.k();
                com.blackcity.ui.d.i(fArrK[0], fArrK[1], fArrK[2], ((i * 0.85f) / 100.0f) + 0.15f);
                HudEditor.A();
            } else {
                if (!z || HudEditor.x == null) {
                    return;
                }
                HudEditor.x.g(((i * 0.85f) / 100.0f) + 0.15f);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public class h implements View.OnClickListener {
        public final /* synthetic */ int a;

        public h(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HudEditor.S(this.a);
        }
    }

    public static final class i extends View {
        public final int a;
        public final int b;
        public float c;
        public float d;
        public float e;
        public float f;
        public final Bitmap g;
        public final Paint h;
        public final Paint i;
        public final Paint j;
        public final RectF k;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int iRound = Math.round((i.this.i() * 2.0f) + (HudEditor.z * 34.0f));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i.this.getLayoutParams();
                layoutParams.width = iRound;
                layoutParams.height = Math.round(HudEditor.z * 18.0f) + iRound;
                i.this.setLayoutParams(layoutParams);
                i iVar = i.this;
                float f = iRound / 2.0f;
                iVar.setTranslationX(iVar.b() - f);
                i iVar2 = i.this;
                iVar2.setTranslationY(iVar2.c() - f);
                i.this.invalidate();
            }
        }

        public i(Context context, int i, int i2) {
            super(context);
            this.h = new Paint(3);
            Paint paint = new Paint(1);
            this.i = paint;
            Paint paint2 = new Paint(1);
            this.j = paint2;
            this.k = new RectF();
            this.a = i;
            this.b = i2;
            float[] fArrNLer = HudEditor.nLer(i2);
            this.c = fArrNLer[0];
            this.d = fArrNLer[1];
            this.e = fArrNLer[2];
            this.f = fArrNLer[3];
            this.g = HudEditor.L(context, HudEditor.a[i][2]);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            paint2.setTypeface(HudEditor.A);
            paint2.setTextAlign(Paint.Align.CENTER);
            paint2.setShadowLayer(HudEditor.z * 3.0f, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
            setWillNotDraw(false);
        }

        public void a() {
            post(new a());
        }

        public float b() {
            return this.c * d();
        }

        public float c() {
            return this.d * e();
        }

        public float d() {
            if (((View) getParent()) == null) {
                return 1.0f;
            }
            return r0.getWidth() / 640.0f;
        }

        public float e() {
            if (((View) getParent()) == null) {
                return 1.0f;
            }
            return r0.getHeight() / 448.0f;
        }

        public void f(float f, float f2) {
            if (((View) getParent()) == null) {
                return;
            }
            float fI = i();
            float fMax = Math.max(fI, Math.min(r0.getWidth() - fI, f));
            float fMax2 = Math.max(fI, Math.min(r0.getHeight() - fI, f2));
            this.c = fMax / d();
            float fE = fMax2 / e();
            this.d = fE;
            HudEditor.nEscrever(this.b, this.c, fE, this.e, this.f);
            float width = getWidth() / 2.0f;
            setTranslationX(b() - width);
            setTranslationY(c() - width);
        }

        public void g(float f) {
            float fMax = Math.max(0.15f, Math.min(1.0f, f));
            if (this.b < HudEditor.E.length) {
                HudEditor.E[this.b] = fMax;
            }
            HudEditor.nAlfa(this.b, fMax);
            invalidate();
            if (HudEditor.x == this) {
                HudEditor.A();
            }
        }

        public void h(float f) {
            float fMax = Math.max(9.0f, Math.min(64.0f, f));
            float f2 = fMax / this.e;
            this.e = fMax;
            float f3 = this.f * f2;
            this.f = f3;
            HudEditor.nEscrever(this.b, this.c, this.d, fMax, f3);
            a();
            if (HudEditor.x == this) {
                HudEditor.A();
            }
        }

        public float i() {
            return this.e * d();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float width = getWidth() / 2.0f;
            float fI = i();
            if (this.g != null) {
                this.h.setAlpha(Math.round((this.b < HudEditor.E.length ? HudEditor.E[this.b] : 1.0f) * 255.0f * 0.9f));
                float f = width - fI;
                float f2 = width + fI;
                this.k.set(f, f, f2, f2);
                canvas.drawBitmap(this.g, (Rect) null, this.k, this.h);
            }
            boolean z = HudEditor.x == this;
            this.i.setColor(z ? -1323647 : -1426063361);
            this.i.setStrokeWidth(HudEditor.z * (z ? 3.0f : 1.5f));
            this.i.setPathEffect(z ? new DashPathEffect(new float[]{HudEditor.z * 10.0f, HudEditor.z * 6.0f}, 0.0f) : null);
            canvas.drawCircle(width, width, (HudEditor.z * 5.0f) + fI, this.i);
            this.j.setTextSize(HudEditor.z * 11.0f);
            canvas.drawText(HudEditor.a[this.a][1], width, fI + width + (HudEditor.z * 18.0f), this.j);
        }
    }

    public static final class j extends View {
        public final Paint a;
        public final Paint b;

        public j(Context context) {
            super(context);
            Paint paint = new Paint(1);
            this.a = paint;
            Paint paint2 = new Paint(1);
            this.b = paint2;
            paint.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            paint2.setTypeface(HudEditor.A);
            paint2.setTextAlign(Paint.Align.CENTER);
            paint2.setShadowLayer(HudEditor.z * 3.0f, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
            setWillNotDraw(false);
            setClickable(false);
            setFocusable(false);
        }

        public boolean a(float f, float f2) {
            RectF rectFL = Armas.L();
            if (rectFL == null) {
                return false;
            }
            rectFL.inset(HudEditor.z * (-14.0f), HudEditor.z * (-14.0f));
            return rectFL.contains(f, f2);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            RectF rectFL = Armas.L();
            if (rectFL == null) {
                postInvalidateDelayed(120L);
                return;
            }
            rectFL.inset(HudEditor.z * (-6.0f), HudEditor.z * (-6.0f));
            this.a.setColor(HudEditor.G ? -1323647 : -1426063361);
            this.a.setStrokeWidth(HudEditor.z * (HudEditor.G ? 3.0f : 1.5f));
            this.a.setPathEffect(HudEditor.G ? new DashPathEffect(new float[]{HudEditor.z * 10.0f, HudEditor.z * 6.0f}, 0.0f) : null);
            canvas.drawRoundRect(rectFL, HudEditor.z * 12.0f, HudEditor.z * 12.0f, this.a);
            this.b.setTextSize(HudEditor.z * 11.0f);
            canvas.drawText("ARMAS", rectFL.centerX(), rectFL.top - (HudEditor.z * 6.0f), this.b);
        }
    }

    public static final class k extends View {
        public final Paint a;
        public final Paint b;

        public k(Context context) {
            super(context);
            Paint paint = new Paint(1);
            this.a = paint;
            Paint paint2 = new Paint(1);
            this.b = paint2;
            paint.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            paint2.setTypeface(HudEditor.A);
            paint2.setTextAlign(Paint.Align.CENTER);
            paint2.setShadowLayer(HudEditor.z * 3.0f, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
            setWillNotDraw(false);
            setClickable(false);
            setFocusable(false);
        }

        public boolean a(float f, float f2) {
            RectF rectFS = com.blackcity.ui.d.s();
            if (rectFS == null) {
                return false;
            }
            rectFS.inset(HudEditor.z * (-12.0f), HudEditor.z * (-12.0f));
            return rectFS.contains(f, f2);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            RectF rectFS = com.blackcity.ui.d.s();
            if (rectFS == null) {
                postInvalidateDelayed(120L);
                return;
            }
            float fMax = (Math.max(rectFS.width(), rectFS.height()) / 2.0f) + (HudEditor.z * 6.0f);
            this.a.setColor(HudEditor.J ? -1323647 : -1426063361);
            this.a.setStrokeWidth(HudEditor.z * (HudEditor.J ? 3.0f : 1.5f));
            this.a.setPathEffect(HudEditor.J ? new DashPathEffect(new float[]{HudEditor.z * 10.0f, HudEditor.z * 6.0f}, 0.0f) : null);
            canvas.drawCircle(rectFS.centerX(), rectFS.centerY(), fMax, this.a);
            this.b.setTextSize(HudEditor.z * 11.0f);
            canvas.drawText("CELULAR", rectFS.centerX(), (rectFS.centerY() - fMax) - (HudEditor.z * 6.0f), this.b);
        }
    }

    static {
        int i2 = 0;
        String[] strArr = {"A PÉ", "CARRO", "MOTO", "HELI", "BARCO"};
        k = strArr;
        m = new TextView[strArr.length];
        while (true) {
            float[] fArr = E;
            if (i2 >= fArr.length) {
                return;
            }
            fArr[i2] = 1.0f;
            i2++;
        }
    }

    public static void A() {
        if (G) {
            float[] fArrX = Armas.x();
            t.setProgress(Math.round((fArrX[2] - 0.6f) * 100.0f));
            TextView textView = i;
            Locale locale = Locale.US;
            textView.setText(String.format(locale, "TAMANHO %d%%", Integer.valueOf(Math.round(fArrX[2] * 100.0f))));
            u.setProgress(Math.round(((fArrX[3] - 0.15f) / 0.85f) * 100.0f));
            j.setText(String.format(locale, "VISÍVEL %d%%", Integer.valueOf(Math.round(fArrX[3] * 100.0f))));
            return;
        }
        if (J) {
            float[] fArrK = com.blackcity.ui.d.k();
            t.setProgress(Math.round((fArrK[2] - 0.6f) * 100.0f));
            TextView textView2 = i;
            Locale locale2 = Locale.US;
            textView2.setText(String.format(locale2, "TAMANHO %d%%", Integer.valueOf(Math.round(fArrK[2] * 100.0f))));
            u.setProgress(Math.round(((fArrK[3] - 0.15f) / 0.85f) * 100.0f));
            j.setText(String.format(locale2, "VISÍVEL %d%%", Integer.valueOf(Math.round(fArrK[3] * 100.0f))));
            return;
        }
        i iVar = x;
        if (iVar == null) {
            return;
        }
        t.setProgress(Math.round(((iVar.e - 9.0f) / 55.0f) * 100.0f));
        TextView textView3 = i;
        Locale locale3 = Locale.US;
        textView3.setText(String.format(locale3, "TAMANHO %d%%", Integer.valueOf(Math.round((x.e / 24.0f) * 100.0f))));
        float f2 = E[x.b];
        u.setProgress(Math.round(((f2 - 0.15f) / 0.85f) * 100.0f));
        j.setText(String.format(locale3, "VISÍVEL %d%%", Integer.valueOf(Math.round(f2 * 100.0f))));
    }

    public static SeekBar B(Context context, int i2) {
        SeekBar seekBar = new SeekBar(context);
        seekBar.setMax(100);
        seekBar.setProgress(i2);
        try {
            Drawable progressDrawable = seekBar.getProgressDrawable();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            progressDrawable.setColorFilter(-1323647, mode);
            seekBar.getThumb().setColorFilter(-1, mode);
        } catch (Throwable unused) {
        }
        return seekBar;
    }

    public static TextView C(Context context, String str, int i2, int i3, View.OnClickListener onClickListener) {
        TextView textViewC0 = c0(context, str, z * 14.0f, -1);
        textViewC0.setGravity(17);
        textViewC0.setPadding(U(16.0f), U(9.0f), U(16.0f), U(9.0f));
        textViewC0.setBackground(I(i2, i3, 1728053247, U(10.0f)));
        textViewC0.setOnClickListener(onClickListener);
        return textViewC0;
    }

    public static void D() {
        x(null);
        try {
            n = new JSONObject(o);
        } catch (Throwable unused) {
        }
        try {
            File file = new File(d.getExternalFilesDir(null), "Adjustable.cfg.bak");
            if (file.isFile()) {
                file.renameTo(new File(d.getExternalFilesDir(null), "Adjustable.cfg"));
            }
        } catch (Throwable unused2) {
        }
        int i2 = 0;
        while (true) {
            String[][] strArr = a;
            if (i2 >= strArr.length) {
                break;
            }
            float[][] fArr = C;
            if (fArr != null && fArr[i2] != null) {
                int iM = M(strArr[i2][0]);
                float[] fArr2 = C[i2];
                nEscrever(iM, fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
            }
            i2++;
        }
        if (D != null) {
            int i3 = 0;
            while (true) {
                float[] fArr3 = E;
                if (i3 >= fArr3.length) {
                    break;
                }
                float f2 = fArr3[i3];
                float f3 = D[i3];
                if (f2 != f3) {
                    fArr3[i3] = f3;
                    nAlfa(i3, f3);
                }
                i3++;
            }
        }
        float[] fArr4 = H;
        if (fArr4 != null) {
            Armas.s(fArr4[0], fArr4[1], fArr4[2], fArr4[3]);
        }
        float[] fArr5 = K;
        if (fArr5 != null) {
            com.blackcity.ui.d.i(fArr5[0], fArr5[1], fArr5[2], fArr5[3]);
        }
        H();
    }

    public static void E(String str) {
        int iM;
        if (str == null || !str.equals(r)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String[] strArr : a) {
                if ("1".equals(strArr[3]) && (iM = M(strArr[0])) >= 0 && !jSONObject.has(strArr[0])) {
                    float[] fArrNLer = nLer(iM);
                    float[] fArr = (float[]) q.get(Integer.valueOf(iM));
                    if (fArr == null || Math.abs(fArrNLer[0] - fArr[0]) >= 0.5f || Math.abs(fArrNLer[1] - fArr[1]) >= 0.5f || Math.abs(fArrNLer[2] - fArr[2]) >= 0.25f || Math.abs(fArrNLer[3] - fArr[3]) >= 0.25f) {
                        JSONArray jSONArray = new JSONArray();
                        for (float f2 : fArrNLer) {
                            jSONArray.put(f2);
                        }
                        jSONObject.put(strArr[0], jSONArray);
                    }
                }
            }
            if (jSONObject.length() > 0) {
                n.put(str, jSONObject);
            } else {
                n.remove(str);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "guardar perfil: " + th);
        }
    }

    public static void F(Activity activity) {
        z = activity.getResources().getDisplayMetrics().density;
        try {
            A = Typeface.createFromAsset(activity.getAssets(), "bc_lancador/RobotoCondensed-ExtraBold.ttf");
        } catch (Throwable unused) {
            A = Typeface.create("sans-serif-condensed", 1);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        e = frameLayout;
        frameLayout.setBackgroundColor(1711276032);
        e.setClickable(true);
        e.setFocusable(false);
        e.setVisibility(8);
        a aVar = new a(activity, activity);
        f = aVar;
        e.addView(aVar, new FrameLayout.LayoutParams(-1, -1));
        f.addOnLayoutChangeListener(new b());
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(U(14.0f), U(8.0f), U(14.0f), U(8.0f));
        linearLayout.setBackground(I(-266987492, -268106489, -1323647, U(14.0f)));
        TextView textViewC0 = c0(activity, "HUD", z * 18.0f, -1);
        g = textViewC0;
        linearLayout.addView(textViewC0);
        int i2 = 0;
        while (true) {
            String[] strArr = k;
            if (i2 >= strArr.length) {
                linearLayout.addView(new View(activity), new LinearLayout.LayoutParams(U(18.0f), 1));
                linearLayout.addView(C(activity, "RESTAURAR", -12961222, -15066598, new c()));
                linearLayout.addView(G(activity));
                linearLayout.addView(C(activity, "CANCELAR", -10860518, -15526369, new d()));
                linearLayout.addView(G(activity));
                linearLayout.addView(C(activity, "SALVAR", -9971654, -13722090, new e()));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 49);
                layoutParams.topMargin = U(8.0f);
                e.addView(linearLayout, layoutParams);
                linearLayout.setClickable(true);
                LinearLayout linearLayout2 = new LinearLayout(activity);
                v = linearLayout2;
                linearLayout2.setOrientation(0);
                v.setGravity(16);
                v.setPadding(U(16.0f), U(8.0f), U(16.0f), U(8.0f));
                v.setBackground(I(-266987492, -268106489, -1323647, U(14.0f)));
                v.setClickable(true);
                TextView textViewC02 = c0(activity, "", z * 15.0f, -1);
                h = textViewC02;
                v.addView(textViewC02, new LinearLayout.LayoutParams(U(150.0f), -2));
                TextView textViewC03 = c0(activity, "TAMANHO 100%", z * 12.0f, -926553);
                i = textViewC03;
                v.addView(textViewC03, new LinearLayout.LayoutParams(U(110.0f), -2));
                SeekBar seekBarB = B(activity, 100);
                t = seekBarB;
                v.addView(seekBarB, new LinearLayout.LayoutParams(U(150.0f), -2));
                t.setOnSeekBarChangeListener(new f());
                j = c0(activity, "VISÍVEL 100%", z * 12.0f, -926553);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(U(110.0f), -2);
                layoutParams2.leftMargin = U(14.0f);
                v.addView(j, layoutParams2);
                SeekBar seekBarB2 = B(activity, 100);
                u = seekBarB2;
                v.addView(seekBarB2, new LinearLayout.LayoutParams(U(150.0f), -2));
                u.setOnSeekBarChangeListener(new g());
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 81);
                layoutParams3.bottomMargin = U(10.0f);
                e.addView(v, layoutParams3);
                v.setVisibility(4);
                TextView textViewC04 = c0(activity, "Arraste os botões. Pinça ou a barra muda o tamanho.", z * 12.0f, -855638017);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2, 49);
                layoutParams4.topMargin = U(64.0f);
                e.addView(textViewC04, layoutParams4);
                return;
            }
            TextView[] textViewArr = m;
            TextView textViewA = a(activity, strArr[i2], i2);
            textViewArr[i2] = textViewA;
            linearLayout.addView(textViewA);
            i2++;
        }
    }

    public static View G(Context context) {
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(U(8.0f), 1));
        return view;
    }

    public static void H() {
        FrameLayout frameLayout = e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        x = null;
        G = false;
        J = false;
        try {
            Armas.C(false);
        } catch (Throwable unused) {
        }
        try {
            com.blackcity.ui.d.o(false);
        } catch (Throwable unused2) {
        }
        s = -99;
        try {
            com.blackcity.ui.g.J0();
        } catch (Throwable unused3) {
        }
    }

    public static GradientDrawable I(int i2, int i3, int i4, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i2, i3});
        gradientDrawable.setCornerRadius(f2);
        if (i4 != 0) {
            gradientDrawable.setStroke(Math.max(1, U(1.4f)), i4);
        }
        return gradientDrawable;
    }

    public static void J(File file, String str) throws Exception {
        File file2 = new File(file.getPath() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(str.getBytes(Key.STRING_CHARSET_NAME));
            fileOutputStream.close();
            if (file2.renameTo(file)) {
                return;
            }
            file.delete();
            if (file2.renameTo(file)) {
                return;
            }
            throw new Exception("não gravou " + file);
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    public static String K(int i2) {
        switch (i2) {
            case 3:
            case 4:
            case 7:
            case 8:
                return "heli";
            case 5:
                return "barco";
            case 6:
            default:
                return null;
            case 9:
            case 10:
                return "moto";
        }
    }

    public static Bitmap L(Context context, String str) {
        try {
            InputStream inputStreamOpen = context.getAssets().open("bc_hud/botoes/" + str + ".png");
            try {
                return BitmapFactory.decodeStream(inputStreamOpen);
            } finally {
                inputStreamOpen.close();
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int M(String str) {
        int iNTotal = nTotal();
        for (int i2 = 0; i2 < iNTotal; i2++) {
            if (str.equals(nNome(i2))) {
                return i2;
            }
        }
        return -1;
    }

    public static ArrayList N() {
        int iM;
        ArrayList arrayList = new ArrayList();
        for (String[] strArr : a) {
            if ("1".equals(strArr[3]) && (iM = M(strArr[0])) >= 0 && !arrayList.contains(Integer.valueOf(iM))) {
                arrayList.add(Integer.valueOf(iM));
            }
        }
        return arrayList;
    }

    public static String O(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            int i2 = 0;
            while (i2 < length) {
                int i3 = fileInputStream.read(bArr, i2, length - i2);
                if (i3 < 0) {
                    break;
                }
                i2 += i3;
            }
            String str = new String(bArr, 0, i2, Key.STRING_CHARSET_NAME);
            fileInputStream.close();
            return str;
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    public static byte[] P(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            int i2 = 0;
            while (i2 < length) {
                int i3 = fileInputStream.read(bArr, i2, length - i2);
                if (i3 < 0) {
                    break;
                }
                i2 += i3;
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }

    public static void Q() {
        B = null;
        try {
            File file = new File(d.getExternalFilesDir(null), "bc_hud_layout.json");
            if (file.isFile()) {
                JSONObject jSONObject = new JSONObject(O(file));
                B = jSONObject.optJSONObject("hud");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("perfis");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                n = jSONObjectOptJSONObject;
            }
        } catch (Throwable unused) {
        }
        p = true;
    }

    public static boolean R() {
        if (c) {
            boolean z2 = b;
            if (z2) {
                return z2;
            }
            if (!Lancador.T()) {
                return false;
            }
            c = false;
        }
        if (d == null) {
            return false;
        }
        c = true;
        if (Lancador.T()) {
            try {
                b = nIniciar();
            } catch (Throwable unused) {
                b = false;
            }
            return b;
        }
        try {
            Activity activity = d;
            File file = new File(activity != null ? activity.getFilesDir() : null, "bchud");
            File file2 = new File(file, "libbchud.so");
            InputStream inputStreamOpen = d.getAssets().open("bc_nativo/bchud.bin");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[16384];
                while (true) {
                    int i2 = inputStreamOpen.read(bArr);
                    if (i2 <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                inputStreamOpen.close();
                if (!file2.isFile() || file2.length() != byteArray.length || !Arrays.equals(byteArray, P(file2))) {
                    file.mkdirs();
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(byteArray);
                    } finally {
                        fileOutputStream.close();
                    }
                }
                System.load(file2.getAbsolutePath());
                b = nIniciar();
            } catch (Throwable th) {
                inputStreamOpen.close();
                throw th;
            }
        } catch (Throwable th2) {
            Log.w("BCUI", "editor de HUD sem a ponte nativa: " + th2);
            b = false;
        }
        return b;
    }

    public static void S(int i2) {
        int iM;
        String str;
        int i3 = y;
        if (i3 >= 0) {
            String[] strArr = l;
            if (i3 < strArr.length && (str = strArr[i3]) != null) {
                E(str);
            }
        }
        String[] strArr2 = l;
        x(i2 < strArr2.length ? strArr2[i2] : null);
        y = i2;
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = m;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4].setBackground(I(i2 == i4 ? -1323647 : 872415231, i2 == i4 ? -3762400 : 587202559, 0, U(16.0f)));
            i4++;
        }
        f.removeAllViews();
        w.clear();
        int i5 = i2 >= 1 ? 1 : 0;
        int i6 = 0;
        while (true) {
            String[][] strArr3 = a;
            if (i6 >= strArr3.length) {
                break;
            }
            if (Integer.parseInt(strArr3[i6][3]) == i5 && (iM = M(strArr3[i6][0])) >= 0) {
                i iVar = new i(d, i6, iM);
                w.add(iVar);
                f.addView(iVar, new FrameLayout.LayoutParams(1, 1));
                iVar.a();
            }
            i6++;
        }
        F = null;
        if (i2 == 0) {
            j jVar = new j(d);
            F = jVar;
            f.addView(jVar, new FrameLayout.LayoutParams(-1, -1));
        }
        I = null;
        if (i2 == 0) {
            k kVar = new k(d);
            I = kVar;
            f.addView(kVar, new FrameLayout.LayoutParams(-1, -1));
        }
        X(null);
    }

    public static boolean T(Activity activity) {
        if (d == null && activity != null) {
            d = activity;
        }
        return R();
    }

    public static int U(float f2) {
        return Math.round(f2 * z);
    }

    public static void V() {
        try {
            File file = new File(d.getExternalFilesDir(null), "Adjustable.cfg");
            File file2 = new File(d.getExternalFilesDir(null), "Adjustable.cfg.bak");
            if (file.isFile()) {
                file2.delete();
                if (!file.renameTo(file2)) {
                    Log.w("BCUI", "Adjustable.cfg não saiu do caminho");
                }
            }
            x(null);
            n = new JSONObject();
            Armas.s(0.118f, 0.045f, 1.0f, 1.0f);
            com.blackcity.ui.d.i(0.025f, 0.435f, 1.0f, 1.0f);
            nRecarregar();
            int i2 = 0;
            while (true) {
                float[] fArr = E;
                if (i2 >= fArr.length) {
                    int i3 = y;
                    y = -1;
                    S(i3);
                    return;
                } else {
                    if (fArr[i2] < 0.995f) {
                        fArr[i2] = 1.0f;
                        nAlfa(i2, 1.0f);
                    }
                    i2++;
                }
            }
        } catch (Throwable th) {
            Log.e("BCUI", "restaurar HUD", th);
        }
    }

    public static void W() {
        int i2;
        String str;
        int i3 = y;
        if (i3 >= 0) {
            String[] strArr = l;
            if (i3 < strArr.length && (str = strArr[i3]) != null) {
                E(str);
            }
        }
        x(null);
        try {
            File externalFilesDir = d.getExternalFilesDir(null);
            StringBuilder sb = new StringBuilder();
            sb.append(";User defined touch control placement. This file contains only positions that have\r\n");
            sb.append("; been modified by the user and is loaded on top of the defaults file.\r\n");
            sb.append("; (IMPÉRIO CITY: gravado pelo editor de HUD)\r\n");
            JSONObject jSONObject = new JSONObject();
            ArrayList arrayList = new ArrayList();
            String[][] strArr2 = a;
            int length = strArr2.length;
            char c2 = 0;
            int i4 = 0;
            while (i4 < length) {
                String[] strArr3 = strArr2[i4];
                if (arrayList.contains(strArr3[c2])) {
                    i2 = i4;
                } else {
                    arrayList.add(strArr3[c2]);
                    int iM = M(strArr3[c2]);
                    if (iM < 0) {
                        i2 = i4;
                    } else {
                        float[] fArrNLer = nLer(iM);
                        Locale locale = Locale.US;
                        Object[] objArr = new Object[5];
                        objArr[c2] = Integer.valueOf(Math.round(fArrNLer[c2]));
                        objArr[1] = Integer.valueOf(Math.round(fArrNLer[1]));
                        objArr[2] = Integer.valueOf(Math.round(fArrNLer[2]));
                        objArr[3] = Integer.valueOf(Math.round(fArrNLer[3]));
                        objArr[4] = strArr3[c2];
                        sb.append(String.format(locale, "PositionAndScale %d, %d, %d, %d ; %s\r\n", objArr));
                        JSONObject jSONObject2 = new JSONObject();
                        i2 = i4;
                        jSONObject2.put("x", fArrNLer[c2] / 640.0d);
                        jSONObject2.put("y", fArrNLer[1] / 448.0d);
                        jSONObject2.put("esc", fArrNLer[2] / 24.0f);
                        jSONObject2.put("sx", fArrNLer[2]);
                        jSONObject2.put("sy", fArrNLer[3]);
                        jSONObject2.put("alfa", iM < E.length ? r8[iM] : 1.0d);
                        c2 = 0;
                        jSONObject.put(strArr3[0], jSONObject2);
                    }
                }
                i4 = i2 + 1;
            }
            J(new File(externalFilesDir, "Adjustable.cfg"), sb.toString());
            new File(externalFilesDir, "Adjustable.cfg.bak").delete();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("widgets", jSONObject);
            JSONObject jSONObject4 = B;
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            jSONObject4.put("armas", Armas.y());
            jSONObject4.put("celular", com.blackcity.ui.d.l());
            B = jSONObject4;
            jSONObject3.put("hud", jSONObject4);
            jSONObject3.put("perfis", n);
            J(new File(externalFilesDir, "bc_hud_layout.json"), jSONObject3.toString(1));
            Log.i("BCUI", "layout da HUD salvo (" + arrayList.size() + " botões)");
        } catch (Throwable th) {
            Log.e("BCUI", "salvar HUD", th);
        }
        H();
    }

    public static void X(i iVar) {
        x = iVar;
        G = false;
        J = false;
        j jVar = F;
        if (jVar != null) {
            jVar.invalidate();
        }
        k kVar = I;
        if (kVar != null) {
            kVar.invalidate();
        }
        Iterator it = w.iterator();
        while (it.hasNext()) {
            ((i) it.next()).invalidate();
        }
        if (iVar == null) {
            v.setVisibility(4);
            return;
        }
        v.setVisibility(0);
        h.setText(a[iVar.a][1]);
        A();
    }

    public static void Y() {
        x = null;
        G = true;
        J = false;
        Iterator it = w.iterator();
        while (it.hasNext()) {
            ((i) it.next()).invalidate();
        }
        j jVar = F;
        if (jVar != null) {
            jVar.invalidate();
        }
        k kVar = I;
        if (kVar != null) {
            kVar.invalidate();
        }
        v.setVisibility(0);
        h.setText("ARMAS");
        A();
    }

    public static void Z() {
        x = null;
        G = false;
        J = true;
        Iterator it = w.iterator();
        while (it.hasNext()) {
            ((i) it.next()).invalidate();
        }
        j jVar = F;
        if (jVar != null) {
            jVar.invalidate();
        }
        k kVar = I;
        if (kVar != null) {
            kVar.invalidate();
        }
        v.setVisibility(0);
        h.setText("CELULAR");
        A();
    }

    public static TextView a(Context context, String str, int i2) {
        TextView textViewC0 = c0(context, str, z * 13.0f, -1);
        textViewC0.setPadding(U(11.0f), U(7.0f), U(11.0f), U(7.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = U(6.0f);
        textViewC0.setLayoutParams(layoutParams);
        textViewC0.setOnClickListener(new h(i2));
        return textViewC0;
    }

    public static void a0(Activity activity) {
        if (L || activity == null) {
            return;
        }
        try {
            if (d == null) {
                d = activity;
            }
            if (R()) {
                L = nSemPausa();
                Log.i("BCUI", "sem menu de pausa nativo: " + L);
                try {
                    Log.i("BCUI", "HUD de toque sempre (sem o modo teclado do GTA): " + nTecladoPc(false));
                } catch (Throwable th) {
                    Log.w("BCUI", "teclado do PC: " + th);
                }
                try {
                    Log.i("BCUI", "andar do modelo: " + nAndarFeminino());
                } catch (Throwable th2) {
                    Log.w("BCUI", "andar: " + th2);
                }
            }
        } catch (Throwable th3) {
            Log.w("BCUI", "sem pausa: " + th3);
        }
    }

    public static boolean b() {
        FrameLayout frameLayout = e;
        return frameLayout != null && frameLayout.getVisibility() == 0;
    }

    public static boolean b0(Activity activity, boolean z2) {
        try {
            if (d == null) {
                d = activity;
            }
            if (R()) {
                return nTecladoPc(z2);
            }
            return false;
        } catch (Throwable th) {
            Log.w("BCUI", "teclado do PC: " + th);
            return false;
        }
    }

    public static void c(Activity activity) {
        if (activity == null) {
            return;
        }
        d = activity;
        if (!R()) {
            Log.w("BCUI", "editor de HUD: ponte nativa indisponível");
            return;
        }
        try {
            if (e == null) {
                F(activity);
                activity.addContentView(e, new ViewGroup.LayoutParams(-1, -1));
            }
            Q();
            H = Armas.x();
            int i2 = 1;
            Armas.C(true);
            K = com.blackcity.ui.d.k();
            com.blackcity.ui.d.o(true);
            x(null);
            C = new float[a.length][];
            D = (float[]) E.clone();
            o = n.toString();
            int i3 = 0;
            while (true) {
                String[][] strArr = a;
                if (i3 >= strArr.length) {
                    break;
                }
                int iM = M(strArr[i3][0]);
                C[i3] = iM < 0 ? null : nLer(iM);
                i3++;
            }
            e.setVisibility(0);
            e.bringToFront();
            y = -1;
            int iD0 = d0();
            String strK = K(iD0);
            if (strK != null) {
                i2 = strK.equals("moto") ? 2 : strK.equals("heli") ? 3 : 4;
            } else if (iD0 < 0) {
                i2 = 0;
            }
            S(i2);
            Log.i("BCUI", "editor de HUD aberto");
        } catch (Throwable th) {
            Log.e("BCUI", "editor de HUD não abriu", th);
        }
    }

    public static TextView c0(Context context, String str, float f2, int i2) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(i2);
        textView.setTypeface(A);
        textView.setTextSize(0, f2);
        float f3 = z;
        textView.setShadowLayer(2.5f * f3, 0.0f, f3 * 0.5f, ViewCompat.MEASURED_STATE_MASK);
        textView.setIncludeFontPadding(false);
        return textView;
    }

    public static int d0() {
        try {
            if (R()) {
                return nTipoVeiculo();
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void e0() {
        int iNTipoVeiculo;
        try {
            if (!b() && b) {
                if (!p) {
                    if (d == null) {
                        return;
                    } else {
                        Q();
                    }
                }
                if ((n.length() == 0 && r == null) || (iNTipoVeiculo = nTipoVeiculo()) == s) {
                    return;
                }
                s = iNTipoVeiculo;
                x(K(iNTipoVeiculo));
            }
        } catch (Throwable th) {
            Log.w("BCUI", "vigiar veículo: " + th);
        }
    }

    public static boolean f0() {
        if (!b()) {
            return false;
        }
        D();
        return true;
    }

    public static boolean g0(Activity activity, boolean z2) {
        try {
            if (d == null) {
                d = activity;
            }
            if (R()) {
                return nZonaSegura(z2);
            }
            return false;
        } catch (Throwable th) {
            Log.w("BCUI", "zona segura: " + th);
            return false;
        }
    }

    public static native boolean nAlfa(int i2, float f2);

    public static native boolean nAndarFeminino();

    public static native int[] nArma();

    public static native boolean nEscrever(int i2, float f2, float f3, float f4, float f5);

    public static native boolean nIniciar();

    public static native float[] nLer(int i2);

    public static native String nNome(int i2);

    public static native boolean nRecarregar();

    public static native boolean nSemPausa();

    public static native boolean nTecladoPc(boolean z2);

    public static native int nTipoVeiculo();

    public static native int nTotal();

    public static native boolean nZonaSegura(boolean z2);

    public static i w(float f2, float f3) {
        Iterator it = w.iterator();
        i iVar = null;
        float f4 = Float.MAX_VALUE;
        while (it.hasNext()) {
            i iVar2 = (i) it.next();
            float fHypot = (float) Math.hypot(f2 - iVar2.b(), f3 - iVar2.c());
            if (fHypot <= Math.max(iVar2.i(), U(26.0f)) && fHypot < f4) {
                iVar = iVar2;
                f4 = fHypot;
            }
        }
        return iVar;
    }

    public static void x(String str) {
        if (R()) {
            String str2 = r;
            if (str == null) {
                if (str2 == null) {
                    return;
                }
            } else if (str.equals(str2)) {
                return;
            }
            try {
                ArrayList arrayListN = N();
                if (r == null) {
                    q.clear();
                    Iterator it = arrayListN.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Integer) it.next()).intValue();
                        q.put(Integer.valueOf(iIntValue), nLer(iIntValue));
                    }
                } else {
                    Iterator it2 = arrayListN.iterator();
                    while (it2.hasNext()) {
                        int iIntValue2 = ((Integer) it2.next()).intValue();
                        float[] fArr = (float[]) q.get(Integer.valueOf(iIntValue2));
                        if (fArr != null) {
                            nEscrever(iIntValue2, fArr[0], fArr[1], fArr[2], fArr[3]);
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject = str == null ? null : n.optJSONObject(str);
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iM = M(next);
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(next);
                        if (iM >= 0 && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 4 && arrayListN.contains(Integer.valueOf(iM))) {
                            nEscrever(iM, (float) jSONArrayOptJSONArray.optDouble(0), (float) jSONArrayOptJSONArray.optDouble(1), (float) jSONArrayOptJSONArray.optDouble(2), (float) jSONArrayOptJSONArray.optDouble(3));
                        }
                    }
                }
                r = str;
                StringBuilder sb = new StringBuilder();
                sb.append("HUD do veículo: ");
                if (str == null) {
                    str = "base";
                }
                sb.append(str);
                Log.i("BCUI", sb.toString());
            } catch (Throwable th) {
                Log.w("BCUI", "perfil da HUD: " + th);
            }
        }
    }

    public static void y(Context context) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (d == null && (context instanceof Activity)) {
                d = (Activity) context;
            }
            File file = new File(context.getExternalFilesDir(null), "bc_hud_layout.json");
            if (file.isFile() && R() && (jSONObjectOptJSONObject = new JSONObject(O(file)).optJSONObject("widgets")) != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    double dOptDouble = jSONObjectOptJSONObject.getJSONObject(next).optDouble("alfa", 1.0d);
                    int iM = M(next);
                    if (iM >= 0) {
                        float[] fArr = E;
                        if (iM < fArr.length && dOptDouble < 0.995d) {
                            float f2 = (float) dOptDouble;
                            fArr[iM] = f2;
                            nAlfa(iM, f2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("BCUI", "layout salvo: " + th);
        }
    }

    public static int[] z() {
        try {
            if (R()) {
                return nArma();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
