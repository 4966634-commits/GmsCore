package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH&¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H&¢\u0006\u0004\b\u0011\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/eje;", "Lcom/oplus/aiunit/vision/rg1;", "Lcom/oplus/aiunit/vision/fje;", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "photoInfo", "", "t", "(Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;)V", "", "numSelectedPhotos", CmcdData.STREAMING_FORMAT_SS, "(I)V", "r", "()I", "q", "u", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class eje extends rg1<fje> {
    public abstract int q();

    public abstract int r();

    public abstract void s(int numSelectedPhotos);

    public abstract void t(@NotNull WatchFacesModel.PhotoInfo photoInfo);

    public abstract void u();
}
