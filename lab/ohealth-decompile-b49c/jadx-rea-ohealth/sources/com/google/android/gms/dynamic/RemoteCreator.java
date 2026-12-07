package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.c;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public abstract class RemoteCreator<T> {
    public final String a;
    public Object b;

    public static class RemoteCreatorException extends Exception {
        public RemoteCreatorException(@NonNull String str) {
            super(str);
        }

        public RemoteCreatorException(@NonNull String str, @NonNull Throwable th) {
            super(str, th);
        }
    }

    public RemoteCreator(@NonNull String str) {
        this.a = str;
    }

    @NonNull
    public abstract T a(@NonNull IBinder iBinder);

    @NonNull
    public final T b(@NonNull Context context) throws RemoteCreatorException {
        if (this.b == null) {
            ise.l(context);
            Context remoteContext = c.getRemoteContext(context);
            if (remoteContext == null) {
                throw new RemoteCreatorException("Could not get remote context.");
            }
            try {
                this.b = a((IBinder) remoteContext.getClassLoader().loadClass(this.a).newInstance());
            } catch (ClassNotFoundException e) {
                throw new RemoteCreatorException("Could not load creator class.", e);
            } catch (IllegalAccessException e2) {
                throw new RemoteCreatorException("Could not access creator.", e2);
            } catch (InstantiationException e3) {
                throw new RemoteCreatorException("Could not instantiate creator.", e3);
            }
        }
        return (T) this.b;
    }
}
