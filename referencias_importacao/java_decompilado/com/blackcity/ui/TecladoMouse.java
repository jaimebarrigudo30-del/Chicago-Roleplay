package com.blackcity.ui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import bc.a6;
import bc.nk;
import bc.ok;
import com.sampmobilerp.game.SAMP;
import com.sampmobilerp.game.ui.UI;

/* loaded from: classes.dex */
abstract class TecladoMouse {
    public static Activity b;
    public static volatile boolean d;
    public static View g;
    public static boolean h;
    public static int i;
    public static boolean j;
    public static int m;
    public static boolean n;
    public static long q;
    public static boolean r;
    public static boolean s;
    public static int v;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static boolean c = true;
    public static int e = 0;
    public static boolean f = true;
    public static float k = Float.NaN;
    public static float l = Float.NaN;
    public static final boolean[] o = new boolean[11];
    public static int p = -1;
    public static final Runnable t = new a();
    public static int u = -1;
    public static final View.OnCapturedPointerListener w = new b();
    public static final Runnable x = new d();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TecladoMouse.p >= 0 && TecladoMouse.o[TecladoMouse.p] && TecladoMouse.r && SystemClock.uptimeMillis() - TecladoMouse.q > 700) {
                    Log.i("BCUI", "teclado: ação " + TecladoMouse.p + " parou de repetir sem soltar: solta (vigia)");
                    TecladoMouse.Z(TecladoMouse.p);
                }
                if (TecladoMouse.A() && (Ponte.N() || TecladoMouse.V() || (TecladoMouse.b != null && !TecladoMouse.b.hasWindowFocus()))) {
                    TecladoMouse.a0(Ponte.N() ? "tela na frente" : TecladoMouse.V() ? "chat/diálogo" : "sem foco");
                }
            } catch (Throwable unused) {
            }
            TecladoMouse.a.postDelayed(this, 100L);
        }
    }

    public class b implements View.OnCapturedPointerListener {
        @Override // android.view.View.OnCapturedPointerListener
        public boolean onCapturedPointer(View view, MotionEvent motionEvent) {
            int actionMasked;
            try {
                actionMasked = motionEvent.getActionMasked();
            } catch (Throwable th) {
                Log.w("BCUI", "mouse: " + th);
            }
            if (actionMasked == 8) {
                float axisValue = motionEvent.getAxisValue(9);
                if (axisValue != 0.0f) {
                    Armas.r(axisValue < 0.0f ? 1 : -1);
                }
                return true;
            }
            if (actionMasked == 2 || actionMasked == 7) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                for (int i = 0; i < motionEvent.getHistorySize(); i++) {
                    x += motionEvent.getHistoricalX(i);
                    y += motionEvent.getHistoricalY(i);
                }
                if (TecladoMouse.d && (x != 0.0f || y != 0.0f)) {
                    TecladoMouse.nMouse(x, y);
                }
            }
            int buttonState = motionEvent.getButtonState();
            if (actionMasked == 12) {
                buttonState &= ~motionEvent.getActionButton();
            }
            if (buttonState != TecladoMouse.i) {
                if (((TecladoMouse.i ^ buttonState) & 1) != 0) {
                    TecladoMouse.b0(6, (buttonState & 1) != 0);
                }
                if (((TecladoMouse.i ^ buttonState) & 2) != 0) {
                    TecladoMouse.b0(7, (buttonState & 2) != 0);
                }
                int unused = TecladoMouse.i = buttonState;
            }
            return true;
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ View a;

        public c(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!TecladoMouse.d || TecladoMouse.j || this.a.hasPointerCapture() || !this.a.hasWindowFocus() || Ponte.N() || TecladoMouse.V()) {
                    return;
                }
                boolean unused = TecladoMouse.j = true;
                Log.i("BCUI", "mouse: o aparelho não deixa capturar o ponteiro: câmera pelo movimento do mouse solto");
            } catch (Throwable unused2) {
            }
        }
    }

    public class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TecladoMouse.d && !TecladoMouse.j) {
                    boolean z = (Ponte.N() || TecladoMouse.V()) ? false : true;
                    boolean zG = TecladoMouse.G();
                    if (TecladoMouse.s && !zG && TecladoMouse.i != 0) {
                        TecladoMouse.b0(6, false);
                        TecladoMouse.b0(7, false);
                        int unused = TecladoMouse.i = 0;
                    }
                    boolean unused2 = TecladoMouse.s = zG;
                    if (!z && zG) {
                        TecladoMouse.Y();
                    } else if (z && !zG && TecladoMouse.f) {
                        TecladoMouse.H();
                    }
                }
                if (TecladoMouse.d && TecladoMouse.j && TecladoMouse.m != 0 && (Ponte.N() || TecladoMouse.V())) {
                    TecladoMouse.b0(6, false);
                    TecladoMouse.b0(7, false);
                    int unused3 = TecladoMouse.m = 0;
                }
            } catch (Throwable unused4) {
            }
            TecladoMouse.a.postDelayed(this, 250L);
        }
    }

    public static boolean A() {
        for (boolean z : o) {
            if (z) {
                return true;
            }
        }
        return (i == 0 && m == 0) ? false : true;
    }

    public static boolean B(View view, float f2, float f3, int[] iArr) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() < 0.05f || (view instanceof SurfaceView)) {
            return false;
        }
        view.getLocationOnScreen(iArr);
        if (f2 < iArr[0] || f3 < iArr[1] || f2 >= r1 + view.getWidth() || f3 >= iArr[1] + view.getHeight()) {
            return false;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (B(viewGroup.getChildAt(childCount), f2, f3, iArr)) {
                    return true;
                }
            }
        }
        return view.isClickable() || view.isLongClickable();
    }

    public static boolean C(float f2, float f3) {
        try {
            return B(b.getWindow().getDecorView(), f2, f3, new int[2]);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void D(int i2, int i3) {
        if (!o[i2] || i3 == 0) {
            b0(i2, true);
            if (i3 == 0) {
                r = false;
            }
        }
        if (i3 > 0 && i2 == p) {
            r = true;
        }
        if (i3 == 0) {
            p = i2;
        }
        q = SystemClock.uptimeMillis();
    }

    public static void E(String str) {
        int i2;
        if (d || (i2 = e) == 2 || b == null) {
            return;
        }
        try {
            if (c) {
                nLigar(true, i2 == 1);
                d = true;
                X();
                f = true;
                H();
                if (!h) {
                    h = true;
                    nk.f(b);
                }
                Log.i("BCUI", "teclado e mouse LIGADOS (" + str + ")");
            }
        } catch (Throwable th) {
            c = false;
            Log.w("BCUI", "teclado e mouse sem a ponte nativa: " + th);
        }
    }

    public static boolean F() {
        return d;
    }

    public static boolean G() {
        try {
            View viewP = P();
            if (viewP != null) {
                return viewP.hasPointerCapture();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void H() {
        View viewP;
        try {
            if (d && !j && (viewP = P()) != null && viewP.hasWindowFocus()) {
                if (!viewP.hasFocus()) {
                    viewP.requestFocus();
                }
                viewP.requestPointerCapture();
                a.postDelayed(new c(viewP), 600L);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "mouse: captura: " + th);
        }
    }

    public static void I(String str) {
        try {
            UI ui = ((SAMP) b).ui;
            if (ui != null) {
                ui._chatSend(str);
            }
        } catch (Throwable unused) {
        }
    }

    public static void J(String str) {
        if (d) {
            a0("modo desligado");
            d = false;
            Y();
            try {
                nLigar(false, false);
            } catch (Throwable unused) {
            }
            Log.i("BCUI", "teclado e mouse desligados (" + str + "): botões de toque de volta");
        }
    }

    public static boolean K() {
        if (u < 0) {
            try {
                Activity activity = b;
                u = (activity == null || !a6.b(activity)) ? 0 : 1;
            } catch (Throwable unused) {
                u = 0;
            }
        }
        return u == 1;
    }

    public static boolean L(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 3 && keyCode != 4 && keyCode != 42 && keyCode != 53 && keyCode != 66 && keyCode != 111 && keyCode != 160 && keyCode != 164 && keyCode != 187) {
            switch (keyCode) {
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    if (keyCode < 131 || keyCode > 142) {
                        if (!d) {
                            if (keyCode == 33 || keyCode == 34 || keyCode == 35) {
                            }
                        }
                    }
                    break;
            }
            return false;
        }
        return false;
    }

    public static boolean M(KeyEvent keyEvent) {
        if (keyEvent != null) {
            try {
                if (O(keyEvent) && !V()) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode != 111 && keyCode != 4 && keyCode != 66 && keyCode != 160 && keyCode != 24 && keyCode != 25 && keyCode != 164 && keyCode != 3 && keyCode != 187 && keyCode != 26) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean N() {
        return d && e == 1;
    }

    public static boolean O(KeyEvent keyEvent) {
        InputDevice device = keyEvent.getDevice();
        if ((keyEvent.getSource() & 257) != 257) {
            return false;
        }
        R(keyEvent, device);
        if (K()) {
            return true;
        }
        return (device == null || device.isVirtual() || device.getKeyboardType() != 2) ? false : true;
    }

    public static View P() {
        View view = g;
        if (view != null && view.isAttachedToWindow()) {
            return g;
        }
        g = null;
        try {
            View viewZ = z(b.getWindow().getDecorView());
            g = viewZ;
            if (viewZ != null) {
                g.setOnCapturedPointerListener(w);
            }
        } catch (Throwable th) {
            Log.w("BCUI", "mouse: sem a tela do jogo: " + th);
        }
        return g;
    }

    public static void Q(Activity activity) {
        if (activity == null) {
            return;
        }
        b = activity;
        try {
            e = Ajustes.P("teclado_mouse");
        } catch (Throwable unused) {
        }
        ok.b(activity);
        int i2 = e;
        if (i2 == 1) {
            E("Config: sempre");
        } else if (i2 == 0 && !K() && d0()) {
            E("teclado físico conectado (DeX/USB/Bluetooth)");
        }
        Handler handler = a;
        Runnable runnable = x;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 500L);
        Runnable runnable2 = t;
        handler.removeCallbacks(runnable2);
        handler.postDelayed(runnable2, 100L);
    }

    public static void R(KeyEvent keyEvent, InputDevice inputDevice) {
        String str;
        if (v >= 6 || keyEvent.getAction() != 0) {
            return;
        }
        v++;
        StringBuilder sb = new StringBuilder();
        sb.append("teclado: tecla ");
        sb.append(KeyEvent.keyCodeToString(keyEvent.getKeyCode()));
        sb.append(" de ");
        if (inputDevice == null) {
            str = "null";
        } else {
            str = inputDevice.getName() + " virtual=" + inputDevice.isVirtual() + " tipo=" + inputDevice.getKeyboardType() + " id=" + inputDevice.getId();
        }
        sb.append(str);
        sb.append(" fonte=0x");
        sb.append(Integer.toHexString(keyEvent.getSource()));
        Log.i("BCUI", sb.toString());
    }

    public static void S(int i2) {
        e = i2;
        if (i2 == 2) {
            J("Config: desligado");
        } else if (i2 == 1) {
            E("Config: sempre");
        }
    }

    public static boolean T(MotionEvent motionEvent) {
        if (motionEvent != null) {
            try {
                if (e == 2 || (!motionEvent.isFromSource(8194) && !motionEvent.isFromSource(131076))) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 12) {
                    int actionButton = motionEvent.getActionButton();
                    if ((m & actionButton) != 0) {
                        if ((actionButton & 1) != 0) {
                            b0(6, false);
                        }
                        if ((actionButton & 2) != 0) {
                            b0(7, false);
                        }
                        m = (~actionButton) & m;
                    }
                }
                if (actionMasked == 10 && (m != 0 || i != 0)) {
                    b0(6, false);
                    b0(7, false);
                    m = 0;
                    i = 0;
                }
                int i2 = 1;
                if (d && j && (actionMasked == 7 || actionMasked == 9)) {
                    float x2 = motionEvent.getX();
                    float y = motionEvent.getY();
                    float axisValue = motionEvent.getAxisValue(27);
                    float axisValue2 = motionEvent.getAxisValue(28);
                    if (axisValue == 0.0f && axisValue2 == 0.0f && actionMasked == 7) {
                        float f2 = k;
                        if (f2 == f2) {
                            axisValue = x2 - f2;
                            axisValue2 = y - l;
                        }
                    }
                    k = x2;
                    l = y;
                    if (f && !Ponte.N() && !V() && (axisValue != 0.0f || axisValue2 != 0.0f)) {
                        if (!n) {
                            n = true;
                            Log.i("BCUI", "mouse solto: 1º movimento dx=" + axisValue + " dy=" + axisValue2 + " (rel " + motionEvent.getAxisValue(27) + ")");
                        }
                        nMouse(axisValue, axisValue2);
                    }
                    return false;
                }
                if (motionEvent.getActionMasked() == 8 && !Ponte.N() && !V()) {
                    float axisValue3 = motionEvent.getAxisValue(9);
                    if (axisValue3 == 0.0f) {
                        return false;
                    }
                    if (axisValue3 >= 0.0f) {
                        i2 = -1;
                    }
                    return Armas.r(i2);
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static void U(KeyEvent keyEvent) {
        int iB;
        if (keyEvent != null) {
            try {
                if (keyEvent.getAction() == 1 && (iB = b(ok.a(keyEvent.getKeyCode()))) >= 0 && o[iB]) {
                    Z(iB);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean V() {
        UI ui;
        try {
            if (!HudEditor.b() && !l.a()) {
                SAMP samp = (SAMP) b;
                if (samp == null || (ui = samp.ui) == null) {
                    return false;
                }
                if (!ui.getKeyboardState()) {
                    if (!samp.ui.getDialogState()) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void W(int i2) {
        try {
            UI ui = ((SAMP) b).ui;
            if (ui != null) {
                ui._sendButtonPanelKey(i2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void X() {
        try {
            nSensibilidade((Math.max(0, Math.min(100, Ajustes.P("cam_sens"))) * 0.012f) + 0.4f, Ajustes.P("inverter") == 1);
        } catch (Throwable unused) {
        }
    }

    public static void Y() {
        try {
            View viewP = P();
            if (viewP != null && viewP.hasPointerCapture()) {
                viewP.releasePointerCapture();
            }
        } catch (Throwable unused) {
        }
        if (i != 0) {
            b0(6, false);
            b0(7, false);
            i = 0;
        }
    }

    public static void Z(int i2) {
        b0(i2, false);
        if (i2 == p) {
            p = -1;
        }
    }

    public static void a() {
        a0("chat");
        Y();
        try {
            nAbrirChat();
        } catch (Throwable unused) {
        }
    }

    public static void a0(String str) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            boolean[] zArr = o;
            if (i2 >= zArr.length) {
                break;
            }
            if (zArr[i2]) {
                b0(i2, false);
                z = true;
            }
            i2++;
        }
        if (i != 0 || m != 0) {
            z = true;
        }
        i = 0;
        m = 0;
        p = -1;
        if (z) {
            Log.i("BCUI", "teclado e mouse: tudo solto (" + str + ")");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(String str) {
        if (str == null) {
            return -1;
        }
        switch (str) {
        }
        return -1;
    }

    public static void b0(int i2, boolean z) {
        if (i2 >= 0) {
            boolean[] zArr = o;
            if (i2 < zArr.length) {
                zArr[i2] = z;
            }
        }
        try {
            nTecla(i2, z);
        } catch (Throwable unused) {
            c = false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c0(KeyEvent keyEvent) {
        if (keyEvent != null) {
            try {
                if (O(keyEvent)) {
                    if (e == 2) {
                        return L(keyEvent);
                    }
                    if (l.a()) {
                        return l.u(keyEvent);
                    }
                    int keyCode = keyEvent.getKeyCode();
                    boolean z = keyEvent.getAction() == 0;
                    boolean z2 = keyEvent.getAction() == 1;
                    boolean z3 = z && keyEvent.getRepeatCount() == 0;
                    String strA = ok.a(keyCode);
                    int iB = b(strA);
                    if (z2 && iB >= 0 && o[iB]) {
                        Z(iB);
                    }
                    if (V()) {
                        return false;
                    }
                    if (!d && z && e == 0 && (strA != null || keyCode == 132)) {
                        E("tecla " + KeyEvent.keyCodeToString(keyCode));
                    }
                    if (iB >= 0) {
                        if (!d) {
                            return L(keyEvent);
                        }
                        if (z) {
                            D(iB, keyEvent.getRepeatCount());
                        }
                        return true;
                    }
                    if (!d) {
                        return L(keyEvent);
                    }
                    if (keyCode == 132) {
                        if (z2) {
                            l.b(b);
                        }
                        return true;
                    }
                    if (strA != null) {
                        switch (strA) {
                            case "interagir":
                                try {
                                    h.z(z, z3, z2);
                                } catch (Throwable unused) {
                                }
                                return true;
                            case "carona":
                                if (z3) {
                                    W(10);
                                }
                                return true;
                            case "jogadores":
                                if (z3) {
                                    W(2);
                                }
                                return true;
                            case "recarregar":
                                if (z3) {
                                    Armas.K();
                                }
                                return true;
                            case "granada":
                                if (z3) {
                                    Armas.v();
                                }
                                return true;
                            case "rolar":
                                if (z3) {
                                    Armas.M();
                                }
                                return true;
                            case "celular":
                                if (z3) {
                                    g.a("celular");
                                }
                                return true;
                            case "camera":
                                if (z3) {
                                    com.blackcity.ui.b.h(b);
                                }
                                return true;
                            case "dancas":
                                if (z3) {
                                    g.a("animacoes");
                                }
                                return true;
                            case "farol":
                                if (z3) {
                                    I("/farol");
                                }
                                return true;
                            case "motor":
                                if (z3) {
                                    I("/motor");
                                }
                                return true;
                            case "trancar":
                                if (z3) {
                                    I("/trancar");
                                }
                                return true;
                            case "adm":
                                if (z3) {
                                    g.a("cargo_adm");
                                }
                                return true;
                            case "chat":
                                if (z3) {
                                    a();
                                }
                                return true;
                            case "mapa":
                                if (z3) {
                                    g.a("mapa");
                                }
                                return true;
                            case "menu":
                                if (keyCode == 111) {
                                    return false;
                                }
                                if (z2) {
                                    a0("menu");
                                    g.a("menu");
                                }
                                return true;
                            case "arma_prox":
                                if (z3) {
                                    Armas.r(1);
                                }
                                return true;
                            case "arma_ant":
                                if (z3) {
                                    Armas.r(-1);
                                }
                                return true;
                            case "soco":
                                if (z3) {
                                    Armas.Q(0);
                                }
                                return true;
                            default:
                                if (strA.startsWith("arma") && strA.length() == 5) {
                                    if (z3) {
                                        Armas.Q(strA.charAt(4) - '0');
                                    }
                                    return true;
                                }
                                break;
                        }
                    }
                    if (keyCode == 42) {
                        if (z3) {
                            W(9);
                        }
                        return true;
                    }
                    if (keyCode == 53) {
                        if (z3) {
                            W(8);
                        }
                        return true;
                    }
                    if (keyCode == 131) {
                        return nk.k(keyEvent);
                    }
                    if (keyCode != 57 && keyCode != 58) {
                        return L(keyEvent);
                    }
                    if (z3) {
                        boolean z4 = !G();
                        f = z4;
                        if (z4) {
                            H();
                        } else {
                            Y();
                        }
                    }
                    return true;
                }
            } catch (Throwable th) {
                Log.w("BCUI", "teclado: " + th);
            }
        }
        return false;
    }

    public static boolean d0() {
        try {
            for (int i2 : InputDevice.getDeviceIds()) {
                InputDevice device = InputDevice.getDevice(i2);
                if (device != null && !device.isVirtual() && (device.getSources() & 257) == 257 && device.getKeyboardType() == 2) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean e0(MotionEvent motionEvent) {
        if (motionEvent != null) {
            try {
                if (d) {
                    int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
                    int actionMasked = motionEvent.getActionMasked();
                    if (toolType == 1 && actionMasked == 0 && e == 0) {
                        J("toque de dedo");
                        return false;
                    }
                    if (toolType == 1 || toolType != 3) {
                        return false;
                    }
                    if (!j) {
                        if (actionMasked == 0 && (motionEvent.getButtonState() & 2) != 0 && !G() && !Ponte.N()) {
                            f = true;
                            H();
                        }
                        return false;
                    }
                    int buttonState = motionEvent.getButtonState();
                    if (actionMasked != 0) {
                        int i2 = m;
                        if (i2 == 0) {
                            return false;
                        }
                        if (actionMasked == 1 || actionMasked == 3) {
                            if ((i2 & 1) != 0) {
                                b0(6, false);
                            }
                            if ((m & 2) != 0) {
                                b0(7, false);
                            }
                            m = 0;
                        }
                        return true;
                    }
                    if (f && !Ponte.N() && !V() && !C(motionEvent.getRawX(), motionEvent.getRawY())) {
                        if (buttonState == 0) {
                            buttonState = 1;
                        }
                        m = buttonState;
                        if ((buttonState & 1) != 0) {
                            b0(6, true);
                        }
                        if ((m & 2) != 0) {
                            b0(7, true);
                        }
                        return true;
                    }
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static native void nAbrirChat();

    public static native boolean nLigar(boolean z, boolean z2);

    public static native void nMouse(float f2, float f3);

    public static native void nSensibilidade(float f2, boolean z);

    public static native void nTecla(int i2, boolean z);

    public static View z(View view) {
        if (view instanceof SurfaceView) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View viewZ = z(viewGroup.getChildAt(i2));
            if (viewZ != null) {
                return viewZ;
            }
        }
        return null;
    }
}
