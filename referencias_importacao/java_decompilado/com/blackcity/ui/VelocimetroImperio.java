package com.blackcity.ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.timepicker.TimeModel;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VelocimetroImperio extends View implements Runnable {
    private static VelocimetroImperio current;
    private static long kmTime;
    private boolean active;
    private boolean alive;
    private Typeface font;
    private float hp;
    private final HashMap<String, Bitmap> images;
    private final Paint p;
    private int pressedButton;
    private float speed;
    private final float[] state;
    private static int km = -1;
    private static int kmVehicle = -1;

    private VelocimetroImperio(Activity activity) {
        super(activity);
        this.state = new float[20];
        this.p = new Paint(3);
        this.images = new HashMap<>();
        this.font = Typeface.DEFAULT_BOLD;
        this.pressedButton = -1;
        setClickable(false);
        setFocusable(false);
        String[] strArr = {"speedometer_off", "speedometer_scale", "speedometer_ablinker_off", "speedometer_lock_icon", "speedometr_fuel_icon", "speedometr_hp_icon", "speedometr_light_off", "speedometr_engine_off_icon", "speedometr_turn_off"};
        for (int i = 0; i < 9; i++) {
            String str = strArr[i];
            try {
                this.images.put(str, BitmapFactory.decodeStream(activity.getAssets().open("imperio_velocimetro/" + str + ".png")));
            } catch (Exception e) {
                Log.w("ImperioVelocimetro", "imagem " + str, e);
            }
        }
        try {
            this.font = Typeface.createFromAsset(activity.getAssets(), "imperio_velocimetro/visby_round_cf_extra_bold.ttf");
        } catch (Exception e2) {
        }
    }

    private int buttonAt(float f, float f2) {
        if (!this.active || getWidth() <= 0 || getHeight() <= 0) {
            return -1;
        }
        float width = (f * 250.0f) / getWidth();
        float height = (f2 * 90.0f) / getHeight();
        if (height < 27.0f || height > 63.0f) {
            return -1;
        }
        if (width < 49.0f || width >= 82.0f) {
            return (width <= 168.0f || width > 201.0f) ? -1 : 1;
        }
        return 0;
    }

    public static void data(JSONObject jSONObject) {
        try {
            if (jSONObject.has("ickm") && jSONObject.has("icve")) {
                int iOptInt = jSONObject.optInt("ickm", -1);
                int iOptInt2 = jSONObject.optInt("icve", -1);
                if (iOptInt < 0 || iOptInt2 <= 0) {
                    km = -1;
                    kmVehicle = -1;
                } else {
                    km = iOptInt;
                    kmVehicle = iOptInt2;
                }
                kmTime = SystemClock.uptimeMillis();
                if (current != null) {
                    current.invalidate();
                }
            }
        } catch (Throwable th) {
            Log.w("ImperioVelocimetro", "dados", th);
        }
    }

    private void img(Canvas canvas, String str, float f, float f2, float f3, float f4) {
        Bitmap bitmap = this.images.get(str);
        if (bitmap != null) {
            this.p.setColor(-1);
            this.p.setAlpha(255);
            this.p.setStyle(Paint.Style.FILL);
            canvas.drawBitmap(bitmap, (Rect) null, new RectF(f, f2, f3 + f, f4 + f2), this.p);
        }
    }

    public static void install(Activity activity) {
        if (activity != null) {
            if (current == null || current.getContext() != activity) {
                if (current != null) {
                    current.alive = false;
                    current.removeCallbacks(current);
                }
                try {
                    VelocimetroImperio velocimetroImperio = new VelocimetroImperio(activity);
                    float f = activity.getResources().getDisplayMetrics().density;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (350.0f * f), (int) (126.0f * f), 81);
                    layoutParams.bottomMargin = (int) (f * 8.0f);
                    activity.addContentView(velocimetroImperio, layoutParams);
                    current = velocimetroImperio;
                } catch (Throwable th) {
                    Log.e("ImperioVelocimetro", "não instalou", th);
                }
            }
        }
    }

    private void text(Canvas canvas, String str, float f, float f2, float f3, int i) {
        this.p.setColor(i);
        this.p.setAlpha(255);
        this.p.setStyle(Paint.Style.FILL);
        this.p.setTypeface(this.font);
        this.p.setTextAlign(Paint.Align.CENTER);
        this.p.setTextSize(f3);
        canvas.drawText(str, f, f2, this.p);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.alive = true;
        post(this);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.alive = false;
        removeCallbacks(this);
        if (current == this) {
            current = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.active) {
            canvas.save();
            canvas.scale(getWidth() / 250.0f, getHeight() / 90.0f);
            int i = PainelVeiculo.Y;
            if (i == 1 || (i < 0 && this.state[15] != 0.0f)) {
                this.p.setColorFilter(new PorterDuffColorFilter(-12982151, PorterDuff.Mode.SRC_IN));
            }
            img(canvas, "speedometr_light_off", 50.0f, 30.0f, 32.0f, 30.0f);
            this.p.setColorFilter(null);
            if (this.state[7] != 0.0f) {
                this.p.setColorFilter(new PorterDuffColorFilter(-12982151, PorterDuff.Mode.SRC_IN));
            }
            img(canvas, "speedometr_engine_off_icon", 168.0f, 30.0f, 32.0f, 30.0f);
            this.p.setColorFilter(null);
            img(canvas, "speedometer_off", 82.0f, 3.0f, 86.0f, 86.0f);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeWidth(4.0f);
            this.p.setStrokeCap(Paint.Cap.BUTT);
            this.p.setColor(-80123);
            canvas.drawArc(new RectF(87.0f, 8.0f, 163.0f, 84.0f), 180.0f, Math.min(1.0f, this.speed / 370.0f) * 180.0f, false, this.p);
            this.p.setStyle(Paint.Style.FILL);
            img(canvas, "speedometer_scale", 82.0f, 3.0f, 86.0f, 43.0f);
            text(canvas, String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf((int) this.speed)), 125.0f, 52.0f, 24.0f, -1);
            text(canvas, "km/h", 125.0f, 61.0f, 8.0f, -5593948);
            img(canvas, "speedometr_fuel_icon", 94.0f, 53.0f, 8.0f, 10.0f);
            text(canvas, "--", 98.0f, 51.0f, 7.0f, -1);
            img(canvas, "speedometr_hp_icon", 150.0f, 54.0f, 11.0f, 9.0f);
            text(canvas, String.format(Locale.US, "%d%%", Integer.valueOf((int) this.hp)), 155.0f, 51.0f, 7.0f, -1);
            text(canvas, (km < 0 || kmVehicle <= 0 || SystemClock.uptimeMillis() - kmTime >= 4000) ? "------" : String.format(Locale.US, "S%05d", Integer.valueOf(Math.min(km, 99999))), 125.0f, 72.0f, 7.0f, -1);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.pressedButton = buttonAt(motionEvent.getX(), motionEvent.getY());
                return this.pressedButton >= 0;
            case 1:
                int i = this.pressedButton;
                this.pressedButton = -1;
                if (i < 0) {
                    return false;
                }
                if (i == buttonAt(motionEvent.getX(), motionEvent.getY())) {
                    try {
                        PainelVeiculo.U(i);
                        performClick();
                    } catch (Throwable th) {
                        Log.w("ImperioVelocimetro", "comando indisponível", th);
                    }
                }
                return true;
            case 2:
            default:
                return this.pressedButton >= 0;
            case 3:
                boolean z = this.pressedButton >= 0;
                this.pressedButton = -1;
                return z;
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.alive) {
            try {
                boolean z = true;
                if (!(PainelVeiculo.i0() && PainelVeiculo.nLer(this.state)) || this.state[0] == 0.0f || this.state[1] == 0.0f || Float.isNaN(this.state[2])) {
                    z = false;
                }
                if (!z || !this.active) {
                    km = -1;
                    kmVehicle = -1;
                }
                this.active = z;
                if (z) {
                    this.speed = Math.max(0.0f, Math.min(999.0f, this.state[2]));
                    this.hp = Math.max(0.0f, Math.min(100.0f, this.state[10] / 10.0f));
                }
                invalidate();
            } catch (Throwable th) {
                this.active = false;
                Log.w("ImperioVelocimetro", "ponte não disponível", th);
            }
            postDelayed(this, this.active ? 100L : 400L);
        }
    }
}
