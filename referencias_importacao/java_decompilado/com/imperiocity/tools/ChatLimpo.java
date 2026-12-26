package com.imperiocity.tools;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import ch.qos.logback.core.spi.AbstractComponentTracker;
import com.google.android.material.badge.BadgeDrawable;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes6.dex */
public final class ChatLimpo {
    private static final int MAX_FILA_PRE_SPAWN = 20;
    private static final int MAX_LINHAS = 60;
    static final String MSG_CLIENTE = "Cliente Iniciado IMPERIO CITY (v2.56, 64-32)";
    static final String MSG_COMANDOS = "Lista de comandos disponíveis /help";
    static final String MSG_CONECTADO = "Conectado preparando o jogo...";
    static final String MSG_CONECTANDO = "Conectando ao Servidor...";
    static final String MSG_ENTROU = "Você entrou com sucesso desejamos um bom jogo!";
    private static final String TAG_CARREGAMENTO = "imperio_carregamento_unico";
    private static Activity activity;
    private static BarraRolagem barra;
    private static LinearLayout containerBox;
    private static FrameLayout overlayView;
    private static ChatScroll scrollView;
    private static TextoComBorda text;
    private static final Handler ui = new Handler(Looper.getMainLooper());
    private static final ArrayDeque<String> lines = new ArrayDeque<>();
    private static final ArrayDeque<String> filaPosSpawn = new ArrayDeque<>();
    private static volatile boolean gotHud = false;
    private static volatile boolean requested = false;
    private static volatile boolean conectandoVisto = false;
    private static volatile boolean conectadoVisto = false;
    private static volatile boolean spawnAnunciado = false;
    private static int attempts = 0;
    private static int ticksPosCarga = 0;
    private static final Runnable handshake = new Runnable() { // from class: com.imperiocity.tools.ChatLimpo.1
        @Override // java.lang.Runnable
        public void run() {
            if (ChatLimpo.gotHud || ChatLimpo.activity == null || ChatLimpo.attempts >= 3) {
                return;
            }
            ChatLimpo.access$208();
            try {
                Class.forName("com.blackcity.ui.g").getMethod("A0", String.class).invoke(null, "/ichud");
            } catch (Throwable th) {
                Log.w("ICChat", "ativar HUD", th);
            }
            if (ChatLimpo.attempts < 3) {
                ChatLimpo.ui.postDelayed(this, AbstractComponentTracker.LINGERING_TIMEOUT);
            }
        }
    };
    private static final Runnable vigiaNativo = new Runnable() { // from class: com.imperiocity.tools.ChatLimpo.2
        @Override // java.lang.Runnable
        public void run() {
            Activity activity2 = ChatLimpo.activity;
            if (activity2 == null || activity2.isFinishing()) {
                return;
            }
            ChatLimpo.ocultarChatNativo();
            boolean zSincronizarVisibilidade = ChatLimpo.sincronizarVisibilidade(activity2);
            BolhasHud.atualizar(ChatLimpo.overlayView);
            if (!zSincronizarVisibilidade) {
                ChatLimpo.alinharAoMinimapa(activity2);
                ChatLimpo.access$608();
            }
            ChatLimpo.ui.postDelayed(this, zSincronizarVisibilidade ? 70L : ChatLimpo.ticksPosCarga < 220 ? 140L : 1200L);
        }
    };

    static final class BarraRolagem extends View {
        private float fim;
        private float inicio;
        private final Paint paint;
        private final float r;
        private final RectF rect;
        private final float stroke;

        BarraRolagem(Context context, float f) {
            super(context);
            this.paint = new Paint(1);
            this.rect = new RectF();
            this.inicio = 0.18f;
            this.fim = 1.0f;
            this.r = Math.max(1.5f, 1.6f * f);
            this.stroke = Math.max(1.0f, f * 0.9f);
        }

        void atualizar(int i, int i2, int i3) {
            if (i2 <= 0 || i3 <= i2 + 4) {
                this.inicio = 0.18f;
                this.fim = 1.0f;
            } else {
                float fMax = Math.max(0.22f, Math.min(0.85f, i2 / i3));
                this.inicio = Math.max(0.0f, Math.min(1.0f, i / Math.max(1, i3 - i2))) * (1.0f - fMax);
                this.fim = this.inicio + fMax;
            }
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            if (width <= 1.0f || height <= 2.0f) {
                return;
            }
            float f = this.stroke * 0.5f;
            float f2 = width - f;
            float f3 = height - f;
            this.rect.set(f, f, f2, f3);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(-1089202145);
            canvas.drawRoundRect(this.rect, this.r, this.r, this.paint);
            float f4 = height - (f * 2.0f);
            float f5 = (this.inicio * f4) + f;
            this.rect.set(f, f5, f2, Math.max((this.r * 2.0f) + f5, (f4 * this.fim) + f));
            this.paint.setColor(-167772161);
            canvas.drawRoundRect(this.rect, this.r, this.r, this.paint);
            this.rect.set(f, f, f2, f3);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(this.stroke);
            this.paint.setColor(-872415232);
            canvas.drawRoundRect(this.rect, this.r, this.r, this.paint);
        }
    }

    static final class ChatScroll extends ScrollView {
        private boolean arrastou;
        private long downTime;
        private float downX;
        private float downY;
        private final int touchSlop;

        ChatScroll(Context context) {
            super(context);
            this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            setVerticalScrollBarEnabled(false);
            setHorizontalScrollBarEnabled(false);
            setOverScrollMode(2);
            setBackgroundColor(0);
        }

        boolean estaNoFundo() {
            return getChildCount() == 0 || getChildAt(0).getMeasuredHeight() - (getScrollY() + getHeight()) <= (this.touchSlop * 2) + 16;
        }

        void notificarBarra() {
            BarraRolagem barraRolagem = ChatLimpo.barra;
            if (barraRolagem == null || getChildCount() == 0) {
                return;
            }
            barraRolagem.atualizar(getScrollY(), getHeight(), getChildAt(0).getHeight());
        }

        @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            notificarBarra();
        }

        @Override // android.view.View
        protected void onScrollChanged(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
            notificarBarra();
        }

        @Override // android.widget.ScrollView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (ChatLimpo.overlayView == null || ChatLimpo.overlayView.getVisibility() != 0) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.downX = motionEvent.getX();
                this.downY = motionEvent.getY();
                this.downTime = motionEvent.getEventTime();
                this.arrastou = false;
            } else if (actionMasked == 2) {
                if (Math.abs(motionEvent.getX() - this.downX) > this.touchSlop || Math.abs(motionEvent.getY() - this.downY) > this.touchSlop) {
                    this.arrastou = true;
                }
            } else if (actionMasked == 1 && !this.arrastou && motionEvent.getEventTime() - this.downTime < 450) {
                ChatLimpo.abrirTeclado();
                return true;
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    static final class TextoComBorda extends TextView {
        private final float dySombra;
        private final float larguraBorda;
        private final float raioSombra;

        TextoComBorda(Context context, float f) {
            super(context);
            this.larguraBorda = Math.max(2.2f, 1.85f * f);
            this.raioSombra = Math.max(1.5f, 1.1f * f);
            this.dySombra = Math.max(0.8f, f * 0.55f);
        }

        @Override // android.widget.TextView, android.view.View
        protected void onDraw(Canvas canvas) {
            TextPaint paint = getPaint();
            ChatUnico.BORDA_ATIVA = true;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(this.larguraBorda);
            paint.clearShadowLayer();
            super.onDraw(canvas);
            ChatUnico.BORDA_ATIVA = false;
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeWidth(0.0f);
            paint.setShadowLayer(this.raioSombra, 0.0f, this.dySombra, -1207959552);
            super.onDraw(canvas);
        }
    }

    private ChatLimpo() {
    }

    static void abrirTeclado() {
        try {
            Method declaredMethod = Class.forName("com.blackcity.ui.TecladoMouse").getDeclaredMethod("a", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, new Object[0]);
        } catch (Throwable th) {
            Log.w("ICChat", "abrir chat", th);
        }
    }

    static /* synthetic */ int access$208() {
        int i = attempts;
        attempts = i + 1;
        return i;
    }

    static /* synthetic */ int access$608() {
        int i = ticksPosCarga;
        ticksPosCarga = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void alinharAoMinimapa(Activity activity2) {
        View viewFindViewById;
        LinearLayout linearLayout = containerBox;
        if (linearLayout == null) {
            return;
        }
        try {
            Resources resources = activity2.getResources();
            int identifier = resources.getIdentifier("icorig_hud_bg", "id", activity2.getPackageName());
            if (identifier != 0 && (viewFindViewById = activity2.findViewById(identifier)) != null && viewFindViewById.getWidth() >= 8) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr);
                View view = (View) linearLayout.getParent();
                if (view != null) {
                    view.getLocationOnScreen(iArr2);
                }
                float f = resources.getDisplayMetrics().density;
                int iMax = Math.max(Math.round(156.0f * f), (iArr[0] - iArr2[0]) + viewFindViewById.getWidth() + Math.round(7.0f * f));
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    if (Math.abs(layoutParams2.leftMargin - iMax) > 2) {
                        int iMax2 = Math.max(resources.getDisplayMetrics().widthPixels, resources.getDisplayMetrics().heightPixels);
                        layoutParams2.leftMargin = iMax;
                        layoutParams2.width = Math.max(Math.round(240.0f * f), Math.min(Math.round(470.0f * f), (iMax2 - iMax) - Math.round(f * 130.0f)));
                        linearLayout.setLayoutParams(layoutParams2);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void anexarInterno(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (!lines.isEmpty() && str.equals(lines.peekLast()) && (MSG_CONECTANDO.equals(str) || MSG_CONECTADO.equals(str))) {
            return;
        }
        lines.addLast(str);
        while (lines.size() > 60) {
            lines.removeFirst();
        }
    }

    static boolean carregamentoAtivo(Activity activity2) {
        View viewFindViewWithTag;
        if (activity2 == null) {
            return false;
        }
        try {
            View decorView = activity2.getWindow().getDecorView();
            if (decorView != null && (viewFindViewWithTag = decorView.findViewWithTag(TAG_CARREGAMENTO)) != null && viewFindViewWithTag.getParent() != null) {
                if (viewFindViewWithTag.getVisibility() == 0) {
                    return true;
                }
            }
        } catch (Throwable th) {
        }
        return false;
    }

    private static Typeface carregarFonte(Activity activity2) {
        try {
            Resources resources = activity2.getResources();
            int identifier = resources.getIdentifier("montserrat_bold", "font", activity2.getPackageName());
            if (identifier != 0) {
                Typeface font = resources.getFont(identifier);
                if (font != null) {
                    return font;
                }
            }
        } catch (Throwable th) {
        }
        return Typeface.create(Typeface.SANS_SERIF, 1);
    }

    static String corrigirCodificacao(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        int length = str.length();
        int i = 0;
        boolean z = false;
        while (i < length - 1) {
            char cCharAt = str.charAt(i);
            i++;
            char cCharAt2 = str.charAt(i);
            if (cCharAt > 255) {
                return str;
            }
            if (cCharAt >= 194 && cCharAt <= 244 && cCharAt2 >= 128 && cCharAt2 <= 191) {
                z = true;
            }
        }
        if (!z) {
            return str;
        }
        try {
            return StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(str.getBytes(StandardCharsets.ISO_8859_1))).toString();
        } catch (Throwable th) {
            return str;
        }
    }

    static boolean ehStatusOuErroImediato(String str) {
        if (MSG_CONECTANDO.equals(str) || MSG_CONECTADO.equals(str)) {
            return true;
        }
        String lowerCase = str.replaceAll("\\{[0-9a-fA-F]{6}(?:[0-9a-fA-F]{2})?\\}", "").toLowerCase(Locale.ROOT);
        return lowerCase.contains("reconectando") || lowerCase.contains("falhou") || lowerCase.contains("cheia") || lowerCase.contains("banido") || lowerCase.contains("perdida") || lowerCase.contains("fechou a conex") || lowerCase.contains("senha") || lowerCase.contains("incorret") || lowerCase.contains("erro") || lowerCase.contains("inválid") || lowerCase.contains("invalido");
    }

    static String normalizarLinha(String str) {
        if (str == null) {
            return "";
        }
        String strTrim = corrigirCodificacao(str).trim();
        if (strTrim.isEmpty()) {
            return "";
        }
        String strTrim2 = strTrim.replaceAll("\\{[0-9a-fA-F]{6}(?:[0-9a-fA-F]{2})?\\}", "").trim();
        if (strTrim2.regionMatches(true, 0, "Black City: ", 0, 12)) {
            strTrim = strTrim2.substring(12).trim();
            strTrim2 = strTrim;
        }
        String lowerCase = strTrim2.toLowerCase(Locale.ROOT);
        return (lowerCase.equals("conectando ao servidor...") || lowerCase.equals("conectando na cidade...") || lowerCase.equals("conectando con la ciudad...") || lowerCase.equals("connecting to the city...") || lowerCase.equals("şehre bağlanılıyor...") || lowerCase.equals("menghubungkan ke kota...")) ? MSG_CONECTANDO : (lowerCase.equals("conectado preparando o jogo...") || lowerCase.equals("conectado. preparando o jogo...") || lowerCase.equals("entrando na cidade...") || lowerCase.equals("entrando a la ciudad...") || lowerCase.equals("entering the city...") || lowerCase.equals("şehre giriliyor...") || lowerCase.equals("masuk ke kota...")) ? MSG_CONECTADO : (lowerCase.startsWith("server: seja bem-vindo") || lowerCase.equals("conta registrada e logada com sucesso!") || lowerCase.equals("login automatico realizado com sucesso!")) ? "" : strTrim;
    }

    static void ocultarChatNativo() {
        try {
            Object obj = Class.forName("com.blackcity.ui.ChatAbasNativo").getField("t").get(null);
            if (obj instanceof View) {
                View view = (View) obj;
                if (view.getVisibility() != 8) {
                    view.setVisibility(8);
                }
            }
        } catch (Throwable th) {
        }
    }

    public static void onLine(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String strCorrigirCodificacao = corrigirCodificacao(str);
        if (strCorrigirCodificacao.contains("§ACAO§")) {
            return;
        }
        if (strCorrigirCodificacao.contains("§HUD§")) {
            gotHud = true;
            return;
        }
        String strTrim = strCorrigirCodificacao.trim();
        if (strTrim.equals("§BC§spawn")) {
            ui.post(new Runnable() { // from class: com.imperiocity.tools.ChatLimpo.6
                @Override // java.lang.Runnable
                public void run() {
                    if (ChatLimpo.spawnAnunciado) {
                        return;
                    }
                    boolean unused = ChatLimpo.spawnAnunciado = true;
                    if (!ChatLimpo.conectandoVisto) {
                        boolean unused2 = ChatLimpo.conectandoVisto = true;
                        ChatLimpo.anexarInterno(ChatLimpo.MSG_CONECTANDO);
                    }
                    if (!ChatLimpo.conectadoVisto) {
                        boolean unused3 = ChatLimpo.conectadoVisto = true;
                        ChatLimpo.anexarInterno(ChatLimpo.MSG_CONECTADO);
                    }
                    ChatLimpo.anexarInterno(ChatLimpo.MSG_ENTROU);
                    ChatLimpo.anexarInterno(ChatLimpo.MSG_COMANDOS);
                    while (!ChatLimpo.filaPosSpawn.isEmpty()) {
                        ChatLimpo.anexarInterno((String) ChatLimpo.filaPosSpawn.pollFirst());
                    }
                    ChatLimpo.renderizarNaUi();
                }
            });
        } else {
            if (strCorrigirCodificacao.contains("§BC§")) {
                return;
            }
            final String strNormalizarLinha = normalizarLinha(strTrim);
            if (strNormalizarLinha.isEmpty()) {
                return;
            }
            ui.post(new Runnable() { // from class: com.imperiocity.tools.ChatLimpo.7
                @Override // java.lang.Runnable
                public void run() {
                    if (ChatLimpo.MSG_CONECTANDO.equals(strNormalizarLinha)) {
                        boolean unused = ChatLimpo.conectandoVisto = true;
                        ChatLimpo.anexarInterno(ChatLimpo.MSG_CONECTANDO);
                        ChatLimpo.renderizarNaUi();
                        return;
                    }
                    if (ChatLimpo.MSG_CONECTADO.equals(strNormalizarLinha)) {
                        if (!ChatLimpo.conectandoVisto) {
                            boolean unused2 = ChatLimpo.conectandoVisto = true;
                            ChatLimpo.anexarInterno(ChatLimpo.MSG_CONECTANDO);
                        }
                        boolean unused3 = ChatLimpo.conectadoVisto = true;
                        ChatLimpo.anexarInterno(ChatLimpo.MSG_CONECTADO);
                        ChatLimpo.renderizarNaUi();
                        return;
                    }
                    if (ChatLimpo.spawnAnunciado || ChatLimpo.ehStatusOuErroImediato(strNormalizarLinha)) {
                        ChatLimpo.anexarInterno(strNormalizarLinha);
                        ChatLimpo.renderizarNaUi();
                    } else if (ChatLimpo.filaPosSpawn.size() < 20) {
                        ChatLimpo.filaPosSpawn.addLast(strNormalizarLinha);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void renderizarNaUi() {
        try {
            ocultarChatNativo();
            Activity activity2 = activity;
            if (activity2 != null) {
                sincronizarVisibilidade(activity2);
            }
            if (text == null) {
                return;
            }
            final ChatScroll chatScroll = scrollView;
            final boolean z = chatScroll == null || chatScroll.estaNoFundo();
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = lines.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(next);
            }
            text.setText(ChatUnico.formatar(sb.toString()));
            if (chatScroll != null) {
                chatScroll.post(new Runnable() { // from class: com.imperiocity.tools.ChatLimpo.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (z) {
                            chatScroll.fullScroll(130);
                        }
                        chatScroll.notificarBarra();
                    }
                });
            }
            if (!spawnAnunciado || requested || activity == null) {
                return;
            }
            requested = true;
            ui.postDelayed(handshake, 1200L);
        } catch (Throwable th) {
            Log.w("ICChat", "render", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean sincronizarVisibilidade(Activity activity2) {
        FrameLayout frameLayout = overlayView;
        boolean zCarregamentoAtivo = carregamentoAtivo(activity2);
        if (frameLayout != null) {
            int i = zCarregamentoAtivo ? 8 : 0;
            if (frameLayout.getVisibility() != i) {
                frameLayout.setVisibility(i);
                if (i == 0) {
                    alinharAoMinimapa(activity2);
                    final ChatScroll chatScroll = scrollView;
                    if (chatScroll != null) {
                        chatScroll.post(new Runnable() { // from class: com.imperiocity.tools.ChatLimpo.3
                            @Override // java.lang.Runnable
                            public void run() {
                                chatScroll.fullScroll(130);
                                chatScroll.notificarBarra();
                            }
                        });
                    }
                }
            }
        }
        return zCarregamentoAtivo;
    }

    public static void start(final Activity activity2) {
        if (activity2 == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ui.post(new Runnable() { // from class: com.imperiocity.tools.ChatLimpo.4
                @Override // java.lang.Runnable
                public void run() {
                    ChatLimpo.start(activity2);
                }
            });
            return;
        }
        try {
            activity = activity2;
            ocultarChatNativo();
            if (text != null && text.getContext() == activity2) {
                sincronizarVisibilidade(activity2);
                return;
            }
            lines.clear();
            filaPosSpawn.clear();
            lines.addLast(MSG_CLIENTE);
            conectandoVisto = false;
            conectadoVisto = false;
            spawnAnunciado = false;
            gotHud = false;
            requested = false;
            attempts = 0;
            ticksPosCarga = 0;
            ui.removeCallbacks(handshake);
            ui.removeCallbacks(vigiaNativo);
            DisplayMetrics displayMetrics = activity2.getResources().getDisplayMetrics();
            float f = displayMetrics.density;
            int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            FrameLayout frameLayout = new FrameLayout(activity2);
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            frameLayout.setBackgroundColor(0);
            frameLayout.setVisibility(carregamentoAtivo(activity2) ? 8 : 0);
            LinearLayout linearLayout = new LinearLayout(activity2);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(48);
            linearLayout.setBackgroundColor(0);
            int iMax2 = Math.max(Math.round(158.0f * f), Math.round(iMax * 0.185f));
            float f2 = iMin;
            int iMax3 = Math.max(Math.round(9.0f * f), Math.round(0.022f * f2));
            int iMax4 = Math.max(Math.round(96.0f * f), Math.round(0.255f * f2));
            int iMax5 = Math.max(Math.round(260.0f * f), Math.min(Math.round(470.0f * f), (iMax - iMax2) - Math.round(130.0f * f)));
            BarraRolagem barraRolagem = new BarraRolagem(activity2, f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Math.max(4, Math.round(4.6f * f)), Math.max(Math.round(76.0f * f), iMax4 - Math.round(14.0f * f)));
            layoutParams.topMargin = Math.round(4.0f * f);
            layoutParams.rightMargin = Math.round(9.5f * f);
            linearLayout.addView(barraRolagem, layoutParams);
            ChatScroll chatScroll = new ChatScroll(activity2);
            ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1, 1.0f);
            TextoComBorda textoComBorda = new TextoComBorda(activity2, f);
            textoComBorda.setGravity(BadgeDrawable.TOP_START);
            textoComBorda.setTextColor(-1709328);
            textoComBorda.setTextSize(0, Math.max(11.5f * f, f2 * 0.0245f));
            textoComBorda.setTypeface(carregarFonte(activity2), 1);
            textoComBorda.setIncludeFontPadding(false);
            textoComBorda.setLineSpacing(Math.max(1.0f, 1.15f * f), 1.0f);
            int iMax6 = Math.max(2, Math.round(f * 2.5f));
            textoComBorda.setPadding(iMax6, iMax6, iMax6, iMax6);
            textoComBorda.setBackgroundColor(0);
            textoComBorda.setText(ChatUnico.formatar(MSG_CLIENTE));
            chatScroll.addView(textoComBorda, new FrameLayout.LayoutParams(-1, -2));
            linearLayout.addView(chatScroll, layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iMax5, iMax4, BadgeDrawable.TOP_START);
            layoutParams3.leftMargin = iMax2;
            layoutParams3.topMargin = iMax3;
            frameLayout.addView(linearLayout, layoutParams3);
            activity2.addContentView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            overlayView = frameLayout;
            containerBox = linearLayout;
            scrollView = chatScroll;
            text = textoComBorda;
            barra = barraRolagem;
            BolhasHud.instalar(activity2, frameLayout, linearLayout);
            ui.post(vigiaNativo);
        } catch (Throwable th) {
            Log.w("ICChat", "inicializar", th);
            text = null;
        }
    }
}
