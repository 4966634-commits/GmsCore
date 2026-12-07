package com.google.android.libraries.wear.companion.watch;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u001aJ\b\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000eH&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0006H&J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H&J&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H&J.\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0006H&J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\u0006\u0010\u0012\u001a\u00020\u0006H&R*\u0010\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/WatchApi;", "", "pairedWatches", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "Lcom/google/android/libraries/wear/companion/watch/WatchApi$PairedWatchesError;", "getPairedWatches", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "refreshPairedWatches", "", "getWatchByPeerId", "watchPeerId", "", "unpairWatch", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/companion/watch/UnpairResult;", "watch", "eraseEsim", "", "delayBondRemoval", "secure", "removeWatchConfiguration", "rePairWatch", "Lcom/google/android/libraries/wear/companion/watch/RePairResult;", "PairedWatchesError", "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface WatchApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/WatchApi$PairedWatchesError;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "API_UNAVAILABLE", "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class PairedWatchesError {
        public static final PairedWatchesError API_UNAVAILABLE;
        public static final PairedWatchesError UNKNOWN;
        private static final /* synthetic */ PairedWatchesError[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            PairedWatchesError pairedWatchesError = new PairedWatchesError("UNKNOWN", 0);
            UNKNOWN = pairedWatchesError;
            PairedWatchesError pairedWatchesError2 = new PairedWatchesError("API_UNAVAILABLE", 1);
            API_UNAVAILABLE = pairedWatchesError2;
            PairedWatchesError[] pairedWatchesErrorArr = {pairedWatchesError, pairedWatchesError2};
            zza = pairedWatchesErrorArr;
            zzb = EnumEntriesKt.enumEntries(pairedWatchesErrorArr);
        }

        private PairedWatchesError(String str, int i) {
        }

        public static EnumEntries<PairedWatchesError> getEntries() {
            return zzb;
        }

        public static PairedWatchesError valueOf(String str) {
            return (PairedWatchesError) Enum.valueOf(PairedWatchesError.class, str);
        }

        public static PairedWatchesError[] values() {
            return (PairedWatchesError[]) zza.clone();
        }
    }

    ValueStream<Result<List<Watch>, PairedWatchesError>> getPairedWatches();

    Watch getWatchByPeerId(String watchPeerId);

    SingleValueStream<RePairResult> rePairWatch(Watch watch);

    void refreshPairedWatches();

    SingleValueStream<UnpairResult> removeWatchConfiguration(Watch watch);

    SingleValueStream<UnpairResult> unpairWatch(Watch watch);

    SingleValueStream<UnpairResult> unpairWatch(Watch watch, boolean eraseEsim);

    SingleValueStream<UnpairResult> unpairWatch(Watch watch, boolean eraseEsim, boolean delayBondRemoval);

    SingleValueStream<UnpairResult> unpairWatch(Watch watch, boolean eraseEsim, boolean delayBondRemoval, boolean secure);
}
