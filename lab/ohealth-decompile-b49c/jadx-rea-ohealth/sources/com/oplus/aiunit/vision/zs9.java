package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.map.model.TrackPoint;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\tJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\tJ\u000f\u0010\u0019\u001a\u00020\u0007H&¢\u0006\u0004\b\u0019\u0010\tJ\u000f\u0010\u001a\u001a\u00020\u0007H&¢\u0006\u0004\b\u001a\u0010\tJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001bH¦@¢\u0006\u0004\b\u001c\u0010\u0017J\u0017\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070!H&¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&¢\u0006\u0004\b&\u0010'¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zs9;", "", "Landroid/content/Context;", "context", "Landroid/view/View;", "f", "(Landroid/content/Context;)Landroid/view/View;", "", CmcdData.STREAM_TYPE_LIVE, "()V", "onStart", Constants.JS_ACTION_ON_RESUME, "onPause", "onStop", "onDestroy", "Landroid/os/Bundle;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "d", "k", "Landroid/graphics/Bitmap;", "j", "", "Lcom/heytap/sports/map/model/TrackPoint;", "e", "()Ljava/util/List;", "Lkotlin/Function0;", "listener", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "points", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)Ljava/util/List;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface zs9 {
    boolean a();

    void c();

    void d();

    @Nullable
    List<TrackPoint> e();

    @NotNull
    View f(@Nullable Context context);

    @Nullable
    Object g(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    List<TrackPoint> h(@NotNull List<? extends TrackPoint> points);

    void i(@NotNull Function0<Unit> listener);

    @Nullable
    Object j(@NotNull Continuation<? super Bitmap> continuation);

    void k();

    void l();

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(@Nullable Bundle outState);

    void onStart();

    void onStop();
}
