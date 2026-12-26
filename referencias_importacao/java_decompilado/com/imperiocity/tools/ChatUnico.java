package com.imperiocity.tools;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.core.view.ViewCompat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes23.dex */
public final class ChatUnico {
    static volatile boolean BORDA_ATIVA = false;
    private static final Pattern TAG = Pattern.compile("\\{([0-9a-fA-F]{6})(?:[0-9a-fA-F]{2})?\\}");
    private static final Pattern MENDIGO = Pattern.compile("(?i)\\[\\s*mendig[oa]\\s*\\]\\s*");
    private static final Pattern BLACK_CITY_UPPER = Pattern.compile("BLACK\\s+CITY");
    private static final Pattern BLACK_CITY_ANY = Pattern.compile("(?i)black\\s*city");
    private static final Pattern USER = Pattern.compile("^(?:\\[[^\\]]{1,16}\\]\\s*)?[A-Za-z0-9_\\[\\]\\.]{1,24}(?:\\s*\\(\\d+\\))?:\\s*.*$");

    public static final class CorSpan extends CharacterStyle {
        private final int cor;

        public CorSpan(int i) {
            this.cor = i;
        }

        public int getCor() {
            return this.cor;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            if (ChatUnico.BORDA_ATIVA) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setColor(-301989888);
            } else {
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(this.cor);
            }
        }
    }

    private ChatUnico() {
    }

    private static void anexarSpan(SpannableStringBuilder spannableStringBuilder, String str, int i) {
        if (str == null || str.isEmpty()) {
            return;
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new CorSpan(i), length, spannableStringBuilder.length(), 33);
    }

    static int corBase(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (USER.matcher(str.trim()).matches()) {
            if ("2E8B57".equals(str2)) {
                return -13726889;
            }
            if ("8A2BE2".equals(str2)) {
                return -7722014;
            }
            if ("174A9C".equals(str2)) {
                return -15250788;
            }
            return "8B5A2B".equals(str2) ? -7644629 : -1;
        }
        if (lowerCase.contains("erro") || lowerCase.contains("invalido") || lowerCase.contains("inválido") || lowerCase.contains("negado") || lowerCase.contains("nao foi possivel") || lowerCase.contains("não foi possível") || lowerCase.contains("incorreta") || lowerCase.contains("falhou") || lowerCase.contains("morreu") || lowerCase.contains("banido") || lowerCase.contains("recusada") || lowerCase.contains("prendeu") || lowerCase.contains("puniu") || lowerCase.contains("expulsou")) {
            return -44488;
        }
        if (lowerCase.contains("aviso") || lowerCase.contains("fome") || lowerCase.contains("atencao") || lowerCase.contains("atenção") || lowerCase.contains("oferta") || lowerCase.contains("perigo") || lowerCase.contains("lotada") || lowerCase.contains("cheia") || lowerCase.contains("reconectando") || lowerCase.contains("tentando de novo")) {
            return -11459;
        }
        if (str2 == null || str2.length() != 6) {
            return -1709328;
        }
        try {
            return Integer.parseInt(str2, 16) | ViewCompat.MEASURED_STATE_MASK;
        } catch (NumberFormatException e) {
            return -1709328;
        }
    }

    public static CharSequence formatar(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String[] strArrSplit = str.split("\\n", -1);
        for (int i = 0; i < strArrSplit.length; i++) {
            if (i > 0) {
                spannableStringBuilder.append('\n');
            }
            formatarLinha(spannableStringBuilder, strArrSplit[i]);
        }
        return spannableStringBuilder;
    }

    private static void formatarLinha(SpannableStringBuilder spannableStringBuilder, String str) {
        int iLastIndexOf;
        if (str == null) {
            return;
        }
        String strLimparMarcasAntigas = limparMarcasAntigas(str);
        String strTrim = TAG.matcher(strLimparMarcasAntigas).replaceAll("").trim();
        if (strTrim.endsWith("[ERRO] Esse Comando Que Você digitou não existe!") && (iLastIndexOf = strTrim.lastIndexOf("[ERRO]")) >= 0) {
            anexarSpan(spannableStringBuilder, strTrim.substring(0, iLastIndexOf), -1);
            anexarSpan(spannableStringBuilder, "[ERRO]", -52429);
            anexarSpan(spannableStringBuilder, strTrim.substring(iLastIndexOf + 6), -1);
            return;
        }
        String lowerCase = strTrim.toLowerCase(Locale.ROOT);
        if (lowerCase.equals("cliente iniciado imperio city (v2.56, 64-32)")) {
            anexarSpan(spannableStringBuilder, "Cliente Iniciado ", -4669236);
            anexarSpan(spannableStringBuilder, "IMPERIO CITY", -14714322);
            anexarSpan(spannableStringBuilder, " (v2.56, 64-32)", -6642770);
            return;
        }
        if (lowerCase.equals("conectando ao servidor...")) {
            anexarSpan(spannableStringBuilder, "Conectando ao Servidor...", -4669236);
            return;
        }
        if (lowerCase.equals("conectado preparando o jogo...")) {
            anexarSpan(spannableStringBuilder, "Conectado preparando o jogo...", -4669236);
            return;
        }
        if (lowerCase.equals("você entrou com sucesso desejamos um bom jogo!")) {
            anexarSpan(spannableStringBuilder, "Você entrou com sucesso desejamos um bom jogo!", -9509025);
            return;
        }
        if (lowerCase.equals("lista de comandos disponíveis /help")) {
            anexarSpan(spannableStringBuilder, "Lista de comandos disponíveis ", -9509025);
            anexarSpan(spannableStringBuilder, "/help", -11744784);
            return;
        }
        Matcher matcher = TAG.matcher(strLimparMarcasAntigas);
        int iEnd = 0;
        String upperCase = null;
        int i = 0;
        while (matcher.find()) {
            if (upperCase == null) {
                upperCase = matcher.group(1).toUpperCase(Locale.US);
            }
            i++;
        }
        String strReplaceAll = TAG.matcher(strLimparMarcasAntigas).replaceAll("");
        if (USER.matcher(strReplaceAll.trim()).matches() || i <= 1) {
            anexarSpan(spannableStringBuilder, strReplaceAll, corBase(strReplaceAll, upperCase));
            return;
        }
        Matcher matcher2 = TAG.matcher(strLimparMarcasAntigas);
        int iCorBase = corBase(strReplaceAll, upperCase);
        while (matcher2.find()) {
            if (matcher2.start() > iEnd) {
                anexarSpan(spannableStringBuilder, strLimparMarcasAntigas.substring(iEnd, matcher2.start()), iCorBase);
            }
            try {
                iCorBase = Integer.parseInt(matcher2.group(1), 16) | ViewCompat.MEASURED_STATE_MASK;
            } catch (NumberFormatException e) {
            }
            iEnd = matcher2.end();
        }
        if (iEnd < strLimparMarcasAntigas.length()) {
            anexarSpan(spannableStringBuilder, strLimparMarcasAntigas.substring(iEnd), iCorBase);
        }
    }

    static String limparMarcasAntigas(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        return BLACK_CITY_ANY.matcher(BLACK_CITY_UPPER.matcher(MENDIGO.matcher(str).replaceAll("")).replaceAll("IMPÉRIO CITY")).replaceAll("IMPÉRIO CITY");
    }
}
