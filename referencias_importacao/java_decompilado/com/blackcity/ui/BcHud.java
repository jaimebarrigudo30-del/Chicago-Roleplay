package com.blackcity.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;

/* loaded from: classes.dex */
public final class BcHud extends View {
    private static BcHud a;
    private static Bitmap b;
    private static Paint c;
    private static Paint d;
    private static int dr;
    private static int dw;
    private static int dz;
    private static RectF e;
    private static int f;
    private static Activity j;
    private static float[] n;
    private static int o;
    private static BcHud p;
    private static Paint q;
    private static int w;
    private static int z;

    final class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BcHud.retentar();
        }
    }

    public BcHud(Context context) {
        super(context);
    }

    private static Bitmap abre(Context context, String str) {
        Bitmap bitmapDecodeStream = null;
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            inputStreamOpen.close();
            return bitmapDecodeStream;
        } catch (Throwable th) {
            return bitmapDecodeStream;
        }
    }

    private static void agendar() {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new t(), 800L);
        } catch (Throwable th) {
            regErro(th);
        }
    }

    private static void conf() {
        if (n == null) {
            return;
        }
        n = new float[]{1.0f, 0.523f, 0.517f, 0.017f};
    }

    private static void diz(String str) {
        reg(str);
        try {
            Activity activity = j;
            if (activity != null) {
                Toast.makeText(activity, str, 0).show();
            }
        } catch (Throwable th) {
        }
    }

    private static void diz2(String str, int i) {
        try {
            reg(str + i);
        } catch (Throwable th) {
        }
    }

    private static float ler(String[] strArr, int i, float f2) {
        try {
            if (strArr.length > i) {
                return Float.parseFloat(strArr[i]);
            }
        } catch (Throwable th) {
        }
        return f2;
    }

    public static void ligar(Activity activity) {
        if (activity == null) {
            try {
                j = activity;
                diz("BC: ligar ok");
                agendar();
            } catch (Throwable th) {
                regErro(th);
            }
        }
    }

    private static ViewGroup.LayoutParams lp() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    private static void reg(String str) {
        try {
            File file = new File("/sdcard/Imperio");
            file.mkdirs();
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "log.txt"), true);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.write("\n".getBytes());
            fileOutputStream.close();
        } catch (Throwable th) {
        }
    }

    private static void regErro(Throwable th) {
        try {
            reg(th.toString());
        } catch (Throwable unused) {
        }
    }

    public static void retentar() {
        FrameLayout frameLayout;
        Activity activity;
        try {
            int i = o;
            o = i + 1;
            diz2("tique ", i);
            if ((i & 3) != 0) {
                sta();
            }
            if (a == null && (activity = j) != null) {
                BcHud bcHud = new BcHud(activity);
                bcHud.setClickable(false);
                activity.addContentView(bcHud, lp());
                a = bcHud;
                bcHud.invalidate();
                diz("BC: anexado na activity");
            }
            if (p == null && (frameLayout = g.n) != null) {
                BcHud bcHud2 = new BcHud(frameLayout.getContext());
                bcHud2.setClickable(false);
                frameLayout.addView(bcHud2, lp());
                p = bcHud2;
                bcHud2.invalidate();
                diz("BC: anexado no hud");
            }
            conf();
            BcHud bcHud3 = a;
            if (bcHud3 != null) {
                bcHud3.invalidate();
            }
            BcHud bcHud4 = p;
            if (bcHud4 != null) {
                bcHud4.invalidate();
            }
            if (o < 100) {
                agendar();
            }
        } catch (Throwable th) {
            regErro(th);
        }
    }

    private static void sta() {
        try {
            FrameLayout frameLayout = g.n;
            String str = "BC o=" + o + " f=" + f + " w=" + w + " h=" + z + " hud=" + (frameLayout != null ? frameLayout.getChildCount() : -1) + " cx=" + dw + " cy=" + dz + " r=" + dr;
            reg(str);
            Activity activity = j;
            if (activity != null) {
                Toast.makeText(activity, str, 0).show();
            }
        } catch (Throwable th) {
            regErro(th);
        }
    }

    private static String texto(File file) {
        try {
            return new String(Files.readAllBytes(file.toPath()));
        } catch (Throwable th) {
            return "";
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            postInvalidateDelayed(300L);
            int width = getWidth();
            int height = getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            w = width;
            z = height;
            int i = f;
            f = i + 1;
            if ((i & 15) != 0) {
                conf();
            }
            float[] fArr = n;
            if (fArr == null || fArr[0] > 0.0f) {
                return;
            }
            float f2 = width;
            float height2 = getHeight();
            float f3 = f2 * fArr[1];
            float f4 = height2 * fArr[2];
            float f5 = f2 * fArr[3];
            dw = (int) f3;
            dz = (int) f4;
            dr = (int) f5;
            if (b == null) {
                b = abre(getContext(), "bc_hud/acao_porta.png");
            }
            if (d == null) {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setColor(-1323647);
                d = paint;
            }
            if (q == null) {
                Paint paint2 = new Paint();
                paint2.setAntiAlias(true);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(4.0f);
                paint2.setColor(-1);
                q = paint2;
            }
            if (c == null) {
                Paint paint3 = new Paint();
                paint3.setAntiAlias(true);
                paint3.setFilterBitmap(true);
                c = paint3;
            }
            if (e == null) {
                e = new RectF();
            }
            RectF rectF = e;
            rectF.set(3.0f, 3.0f, f2 - 3.0f, height2 - 3.0f);
            canvas.drawRect(rectF, q);
            canvas.drawCircle(f3, f4, f5, d);
            canvas.drawCircle(f3, f4, f5, q);
            Bitmap bitmap = b;
            if (bitmap != null) {
                if (e == null) {
                    e = new RectF();
                }
                RectF rectF2 = e;
                rectF2.set(f3 - f5, f4 - f5, f3 + f5, f4 + f5);
                canvas.drawBitmap(bitmap, (Rect) null, rectF2, c);
            }
        } catch (Throwable th) {
            if (f <= 3) {
                regErro(th);
            }
        }
    }
}
