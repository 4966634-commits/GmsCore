package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 2)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000 \n*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\n\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\n\u0010\tJ-\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback$DataType;", "sourceType", "", "b", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback$DataType;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "data", "", "adjacentPageKey", "", "c", "(Ljava/util/List;ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback$DataType;)V", "DataType", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class LoadCallback<T> {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/newhome/page/base/LoadCallback$DataType;", "", "<init>", "(Ljava/lang/String;I)V", "ASYNC", "CACHE", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DataType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DataType[] $VALUES;
        public static final DataType ASYNC = new DataType("ASYNC", 0);
        public static final DataType CACHE = new DataType("CACHE", 1);

        private static final /* synthetic */ DataType[] $values() {
            return new DataType[]{ASYNC, CACHE};
        }

        static {
            DataType[] dataTypeArr$values = $values();
            $VALUES = dataTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr$values);
        }

        private DataType(String str, int i) {
        }

        @NotNull
        public static EnumEntries<DataType> getEntries() {
            return $ENTRIES;
        }

        public static DataType valueOf(String str) {
            return (DataType) Enum.valueOf(DataType.class, str);
        }

        public static DataType[] values() {
            return (DataType[]) $VALUES.clone();
        }
    }

    public final boolean a(@NotNull DataType sourceType) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        return sourceType == DataType.ASYNC;
    }

    public final boolean b(@NotNull DataType sourceType) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        return sourceType == DataType.CACHE;
    }

    public abstract void c(@NotNull List<? extends T> data, int adjacentPageKey, @NotNull DataType sourceType);
}
