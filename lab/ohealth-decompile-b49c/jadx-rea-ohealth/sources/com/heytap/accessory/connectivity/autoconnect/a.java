package com.heytap.accessory.connectivity.autoconnect;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import com.heytap.accessory.connectivity.autoconnect.AutoConnectionManager;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.misc.utils.PlatformUtils;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes3.dex */
public class a {
    public static final String c = "a";
    public static final Object d = new Object();
    public static Integer e = 0;
    public Set<C0263a> a = new HashSet();
    public b b;

    /* renamed from: com.heytap.accessory.connectivity.autoconnect.a$a, reason: collision with other inner class name */
    public static class C0263a {
        public String a;
        public int b;
        public int c;
        public PendingIntent e;
        public int g;
        public int h;
        public int i = 0;
        public int f = 1;
        public boolean d = false;

        public C0263a(String str, int i, int i2, int i3) {
            this.a = str;
            this.b = i;
            this.g = i2;
            this.c = i3;
            Intent intent = new Intent(PlatformUtils.getContext(), (Class<?>) AutoConnectionManager.ReconnectReceiver.class);
            intent.putExtra(Node.ADDRESS, this.a);
            intent.putExtra(NotificationCompat.CATEGORY_TRANSPORT, this.b);
            intent.putExtra("retryMode", this.g);
            intent.putExtra(Constants.EXTRA_UUID, this.c);
            intent.setAction("com.heytap.accessory.action.AUTO_CONNECT");
            synchronized (this) {
                Integer unused = a.e = Integer.valueOf(a.e.intValue() + 1);
            }
            this.e = PendingIntent.getBroadcast(PlatformUtils.getContext(), a.e.intValue(), intent, 0);
            this.h = 0;
        }

        public synchronized String a() {
            return this.a;
        }

        public synchronized void b(int i) {
            this.g = i;
        }

        public synchronized void c(int i) {
            com.heytap.accessory.base.logging.a.a(a.c, "setRetryStatus: value = " + i);
            this.h = i;
        }

        public synchronized void d(int i) {
            com.heytap.accessory.base.logging.a.a(a.c, "setStatus: state = " + i);
            this.i = i;
        }

        public synchronized int e() {
            return this.h;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0263a.class == obj.getClass()) {
                C0263a c0263a = (C0263a) obj;
                if (this.b == c0263a.b && this.c == c0263a.c && this.d == c0263a.d) {
                    return true;
                }
            }
            return false;
        }

        public synchronized int f() {
            return this.i;
        }

        public synchronized int g() {
            return this.b;
        }

        public int h() {
            return this.c;
        }

        public int hashCode() {
            return Objects.hash(this.a, Integer.valueOf(this.b), Integer.valueOf(this.c));
        }

        public boolean i() {
            return this.d;
        }

        public void j() {
            this.f = 1;
        }

        public void k() {
            this.d = true;
        }

        public void a(int i) {
            this.f = i;
        }

        public PendingIntent b() {
            return this.e;
        }

        public int c() {
            int i = this.f;
            if (i == -1) {
                this.f = 0;
            } else if (i == 0) {
                this.f = 2;
            } else {
                if (i >= 256) {
                    return 600;
                }
                int i2 = i * 2;
                this.f = i2;
                if (i2 - i < 4 && i2 != 2) {
                    this.f = i * 4;
                }
            }
            return this.f;
        }

        public synchronized int d() {
            return this.g;
        }
    }

    public a(b bVar) {
        this.b = bVar;
    }

    public static void b(int i) {
    }

    public final boolean a(int i) {
        return i == 0;
    }

    public int c(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB == null) {
            return -1;
        }
        return c0263aB.d();
    }

    public int d(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB == null) {
            return 0;
        }
        return c0263aB.f;
    }

    public boolean e(String str, int i, int i2) {
        return b(str, i, i2) != null;
    }

    public boolean f(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB == null) {
            return false;
        }
        return c0263aB.i();
    }

    public boolean g(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        return c0263aB != null && c0263aB.f() == 1;
    }

    public boolean h(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        return c0263aB != null && c0263aB.f() == 3;
    }

    public boolean i(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        return c0263aB != null && c0263aB.f() == 2;
    }

    public boolean j(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        return c0263aB != null && c0263aB.f() == 4;
    }

    public void k(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB != null) {
            c0263aB.c(3);
        }
    }

    public void l(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB != null) {
            c0263aB.k();
        }
    }

    public void m(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB != null) {
            c0263aB.d(3);
        }
    }

    public void n(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB != null) {
            this.b.a(c0263aB);
            c0263aB.d(0);
            c0263aB.j();
        }
    }

    public void o(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB != null) {
            c0263aB.d(1);
            synchronized (d) {
                int iE = c0263aB.e();
                c0263aB.c(0);
                b(c0263aB, iE);
            }
        }
    }

    public C0263a b(String str, int i, int i2) {
        synchronized (d) {
            try {
                for (C0263a c0263a : this.a) {
                    if (c0263a.a().equals(str) && c0263a.g() == i && c0263a.h() == i2) {
                        return c0263a;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(int i) {
        synchronized (d) {
            try {
                Iterator<C0263a> it = this.a.iterator();
                while (it.hasNext()) {
                    C0263a next = it.next();
                    if (next.g() == i) {
                        this.b.a(next);
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, int i, int i2, int i3) {
        C0263a c0263a = new C0263a(str, i, i2, i3);
        synchronized (d) {
            this.a.add(c0263a);
        }
    }

    public final void a(C0263a c0263a) {
        synchronized (d) {
            this.a.remove(c0263a);
        }
    }

    public void b(String str, int i, int i2, int i3) {
        C0263a c0263aB = b(str, i, i3);
        if (c0263aB != null) {
            c0263aB.b(i2);
        }
    }

    public void a(com.heytap.accessory.base.bean.b bVar) {
        C0263a c0263aB = b(bVar.d(), bVar.h(), bVar.F());
        if (c0263aB != null) {
            c0263aB.d(2);
        }
    }

    public final void b(C0263a c0263a, int i) {
        String str = c;
        com.heytap.accessory.base.logging.a.a(str, "AutoConnectionDetails startReconnectTimer: det = " + c0263a.a + " retry = " + i);
        if ((i & 2) == 2) {
            int iC = c0263a.c() * 1000;
            com.heytap.accessory.base.logging.a.d(str, "startReconnectTimer: retry = " + i + " timer:" + iC);
            if (a(iC)) {
                this.b.a(c0263a.a, c0263a.b, c0263a.g, c0263a.c);
                return;
            }
            if (PlatformUtils.isApiLevelBelowMarshMallow()) {
                this.b.b(iC, c0263a.b());
                return;
            }
            PowerManager powerManager = (PowerManager) PlatformUtils.getContext().getSystemService("power");
            if (powerManager != null && !powerManager.isDeviceIdleMode()) {
                this.b.b(iC, c0263a.b());
            } else {
                this.b.a(iC, c0263a.b());
            }
        }
    }

    public void c() {
        synchronized (d) {
            try {
                for (C0263a c0263a : this.a) {
                    c0263a.j();
                    if (c0263a.i == 1) {
                        com.heytap.accessory.base.logging.a.c(c, "Attempting reconnect of device " + PlatformUtils.getAddrforLog(c0263a.a) + " : " + c0263a.b);
                        a(c0263a, 2);
                        this.b.a(c0263a.b());
                        this.b.a(c0263a.a, c0263a.b, c0263a.h());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(C0263a c0263a, int i) {
        synchronized (d) {
            c0263a.c(i | c0263a.e());
        }
    }

    public void a(String str, int i, int i2) {
        C0263a c0263aB = b(str, i, i2);
        if (c0263aB != null) {
            this.b.a(c0263aB);
            a(c0263aB);
            com.heytap.accessory.base.logging.a.d(c, "Retry removed for address " + str + " transport " + i);
        }
    }
}
