package com.blackcity.ui;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.UByte;
import org.ini4j.Registry;
import org.schabi.newpipe.extractor.stream.Stream;

/* loaded from: classes.dex */
public abstract class i {

    public static final class a extends FilterInputStream {
        public long a;

        public a(InputStream inputStream, long j) {
            super(inputStream);
            this.a = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (this.a <= 0) {
                return -1;
            }
            int i = super.read();
            if (i >= 0) {
                this.a--;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            long j = this.a;
            if (j <= 0) {
                return -1;
            }
            int i3 = super.read(bArr, i, (int) Math.min(i2, j));
            if (i3 > 0) {
                this.a -= i3;
            }
            return i3;
        }
    }

    public static final class b extends InputStream {
        public final InputStream a;
        public long b = 0;
        public boolean c;

        public b(InputStream inputStream) {
            this.a = inputStream;
        }

        public final boolean a() throws IOException, NumberFormatException {
            if (this.c) {
                return false;
            }
            if (this.b > 0) {
                return true;
            }
            String strD = i.d(this.a);
            if (strD != null && strD.isEmpty()) {
                strD = i.d(this.a);
            }
            if (strD == null) {
                this.c = true;
                return false;
            }
            int iIndexOf = strD.indexOf(59);
            if (iIndexOf >= 0) {
                strD = strD.substring(0, iIndexOf);
            }
            long j = Long.parseLong(strD.trim(), 16);
            this.b = j;
            if (j != 0) {
                return true;
            }
            this.c = true;
            return false;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();
        }

        @Override // java.io.InputStream
        public int read() {
            byte[] bArr = new byte[1];
            if (read(bArr, 0, 1) <= 0) {
                return -1;
            }
            return bArr[0] & UByte.MAX_VALUE;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!a()) {
                return -1;
            }
            int i3 = this.a.read(bArr, i, (int) Math.min(i2, this.b));
            if (i3 > 0) {
                this.b -= i3;
            }
            return i3;
        }
    }

    public static final class c {
        public int a;
        public String b;
        public long c = -1;
        public InputStream d;
        public Socket e;
        public HttpURLConnection f;

        public void a() {
            try {
                HttpURLConnection httpURLConnection = this.f;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            } catch (Throwable unused) {
            }
            try {
                InputStream inputStream = this.d;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable unused2) {
            }
            try {
                Socket socket = this.e;
                if (socket != null) {
                    socket.close();
                }
            } catch (Throwable unused3) {
            }
        }
    }

    public static c a(String str, String str2, String str3, long j, int i, int i2) throws IOException {
        Socket socket = new Socket();
        socket.connect(new InetSocketAddress(str, 443), i);
        socket.setSoTimeout(i2);
        try {
            SSLSocket sSLSocket = (SSLSocket) ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(socket, str2, 443, true);
            e(sSLSocket, str2);
            sSLSocket.startHandshake();
            Certificate[] peerCertificates = sSLSocket.getSession().getPeerCertificates();
            if (peerCertificates.length != 0) {
                Certificate certificate = peerCertificates[0];
                if ((certificate instanceof X509Certificate) && c((X509Certificate) certificate, str2)) {
                    c cVar = new c();
                    cVar.e = sSLSocket;
                    try {
                        OutputStream outputStream = sSLSocket.getOutputStream();
                        StringBuilder sb = new StringBuilder();
                        sb.append("GET ");
                        if (!str3.startsWith("/")) {
                            str3 = "/" + str3;
                        }
                        sb.append(str3);
                        sb.append(" HTTP/1.1\r\n");
                        sb.append("Host: ");
                        sb.append(str2);
                        sb.append(Registry.LINE_SEPARATOR);
                        sb.append("User-Agent: ImperioCity/2.56 (Android)\r\n");
                        sb.append("Accept: */*\r\nAccept-Encoding: identity\r\nConnection: close\r\n");
                        if (j > 0) {
                            sb.append("Range: bytes=");
                            sb.append(j);
                            sb.append("-\r\n");
                        }
                        sb.append(Registry.LINE_SEPARATOR);
                        outputStream.write(sb.toString().getBytes("ISO-8859-1"));
                        outputStream.flush();
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(sSLSocket.getInputStream(), 65536);
                        String strD = d(bufferedInputStream);
                        if (strD == null || !strD.startsWith("HTTP/")) {
                            throw new IOException("resposta estranha da origem");
                        }
                        String[] strArrSplit = strD.split(Stream.ID_UNKNOWN);
                        cVar.a = strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1].trim()) : 0;
                        boolean z = false;
                        while (true) {
                            String strD2 = d(bufferedInputStream);
                            if (strD2 == null || strD2.length() <= 0) {
                                break;
                            }
                            int iIndexOf = strD2.indexOf(58);
                            if (iIndexOf > 0) {
                                String strTrim = strD2.substring(0, iIndexOf).trim();
                                Locale locale = Locale.ROOT;
                                String lowerCase = strTrim.toLowerCase(locale);
                                String strTrim2 = strD2.substring(iIndexOf + 1).trim();
                                if (lowerCase.equals("content-type")) {
                                    cVar.b = strTrim2;
                                } else if (lowerCase.equals("content-length")) {
                                    try {
                                        cVar.c = Long.parseLong(strTrim2);
                                    } catch (NumberFormatException unused) {
                                    }
                                } else if (lowerCase.equals("transfer-encoding") && strTrim2.toLowerCase(locale).contains("chunked")) {
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            cVar.d = new b(bufferedInputStream);
                        } else if (cVar.c >= 0) {
                            cVar.d = new a(bufferedInputStream, cVar.c);
                        } else {
                            cVar.d = bufferedInputStream;
                        }
                        return cVar;
                    } catch (IOException e) {
                        cVar.a();
                        throw e;
                    } catch (RuntimeException e2) {
                        cVar.a();
                        throw new IOException("resposta da origem: " + e2);
                    }
                }
            }
            throw new IOException("certificado da origem não é de " + str2);
        } catch (IOException e3) {
            try {
                socket.close();
            } catch (Throwable unused2) {
            }
            throw e3;
        }
    }

    public static boolean c(X509Certificate x509Certificate, String str) {
        String lowerCase;
        Collection<List<?>> subjectAlternativeNames;
        try {
            x509Certificate.checkValidity();
            lowerCase = str.toLowerCase(Locale.ROOT);
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (Throwable unused) {
        }
        if (subjectAlternativeNames == null) {
            return false;
        }
        for (List<?> list : subjectAlternativeNames) {
            if (list != null && list.size() >= 2 && (list.get(0) instanceof Integer) && ((Integer) list.get(0)).intValue() == 2) {
                String lowerCase2 = String.valueOf(list.get(1)).toLowerCase(Locale.ROOT);
                if (lowerCase2.equals(lowerCase)) {
                    return true;
                }
                if (lowerCase2.startsWith("*.")) {
                    String strSubstring = lowerCase2.substring(1);
                    if (lowerCase.endsWith(strSubstring) && lowerCase.indexOf(46) == lowerCase.length() - strSubstring.length()) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public static String d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        do {
            int i = inputStream.read();
            if (i < 0 || i == 10) {
                if (i >= 0 || byteArrayOutputStream.size() != 0) {
                    return byteArrayOutputStream.toString("ISO-8859-1");
                }
                return null;
            }
            if (i != 13) {
                byteArrayOutputStream.write(i);
            }
        } while (byteArrayOutputStream.size() <= 16384);
        throw new IOException("cabeçalho grande demais");
    }

    public static void e(SSLSocket sSLSocket, String str) {
        try {
            try {
                SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                sSLParameters.setServerNames(Collections.singletonList(new SNIHostName(str)));
                sSLSocket.setSSLParameters(sSLParameters);
            } catch (Throwable unused) {
                sSLSocket.getClass().getMethod("setHostname", String.class).invoke(sSLSocket, str);
            }
        } catch (Throwable unused2) {
        }
    }
}
