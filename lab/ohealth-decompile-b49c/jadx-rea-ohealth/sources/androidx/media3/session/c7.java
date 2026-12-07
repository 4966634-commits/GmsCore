package androidx.media3.session;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final /* synthetic */ class c7 implements Executor {
    public final /* synthetic */ MediaLibrarySessionImpl i;

    public /* synthetic */ c7(MediaLibrarySessionImpl mediaLibrarySessionImpl) {
        this.i = mediaLibrarySessionImpl;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.i.postOrRunOnApplicationHandler(runnable);
    }
}
