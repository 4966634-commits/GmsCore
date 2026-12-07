package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0004J!\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001aH&¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/tqp;", "Lcom/oplus/aiunit/vision/rg1;", "Lcom/oplus/aiunit/vision/uqp;", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "r", "()Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "", CmcdData.STREAMING_FORMAT_SS, "()Ljava/lang/String;", "", "u", "()Z", "t", "saveChanges", "", "w", "(Z)V", "v", "isCustom", "Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;", "albumItem", "q", "(ZLcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;)V", "isSelectedCustomAlbum", "Lkotlin/Function0;", "callback", "x", "(ZLkotlin/jvm/functions/Function0;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class tqp extends rg1<uqp> {
    public abstract void q(boolean isCustom, @Nullable AlbumItem albumItem);

    @Nullable
    public abstract FavoriteWatchFace r();

    @NotNull
    public abstract String s();

    public abstract boolean t();

    public abstract boolean u();

    public abstract void v();

    public abstract void w(boolean saveChanges);

    public abstract void x(boolean isSelectedCustomAlbum, @NotNull Function0<Unit> callback);
}
