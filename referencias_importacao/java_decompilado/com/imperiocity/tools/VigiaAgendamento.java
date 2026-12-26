package com.imperiocity.tools;

import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes38.dex */
public final class VigiaAgendamento {
    private static boolean aguardar;
    private static final ArrayList<Tarefa> pendentes = new ArrayList<>();

    private static final class Tarefa {
        Handler h;
        long ms;
        Runnable r;

        Tarefa(Handler handler, Runnable runnable, long j) {
            this.h = handler;
            this.r = runnable;
            this.ms = j;
        }
    }

    private VigiaAgendamento() {
    }

    public static synchronized boolean agendar(Handler handler, Runnable runnable, long j) {
        if (aguardar) {
            pendentes.add(new Tarefa(handler, runnable, j));
            return true;
        }
        return handler.postDelayed(runnable, j);
    }

    public static synchronized void cancelar() {
        pendentes.clear();
        aguardar = false;
    }

    public static synchronized void iniciar() {
        pendentes.clear();
        aguardar = true;
    }

    public static synchronized void liberar() {
        aguardar = false;
        Iterator<Tarefa> it = pendentes.iterator();
        while (it.hasNext()) {
            Tarefa next = it.next();
            try {
                next.h.postDelayed(next.r, next.ms);
            } catch (Throwable th) {
                Log.e("ICPreparacao", "Falha no temporizador de seguranca", th);
            }
        }
        pendentes.clear();
    }
}
