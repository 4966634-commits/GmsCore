package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.database.Cursor;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.VideoItem;
import com.oplus.aiunit.vision.hnp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoRepository$scanVideoList$1", f = "VideoRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nVideoRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoRepository.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$scanVideoList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,206:1\n1021#2,2:207\n*S KotlinDebug\n*F\n+ 1 VideoRepository.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$scanVideoList$1\n*L\n139#1:207,2\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoRepository$scanVideoList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VideoRepository this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 VideoRepository.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoRepository$scanVideoList$1\n*L\n1#1,328:1\n139#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((VideoItem) t2).getAddTime()), Long.valueOf(((VideoItem) t).getAddTime()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRepository$scanVideoList$1(VideoRepository videoRepository, Continuation<? super VideoRepository$scanVideoList$1> continuation) {
        super(2, continuation);
        this.this$0 = videoRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoRepository$scanVideoList$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.this$0.mResolver.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, this.this$0.mVideoProjection, this.this$0.mVideoSelection, this.this$0.mVideoSelectionArgs, "date_added DESC");
                if (cursorQuery != null) {
                    VideoRepository videoRepository = this.this$0;
                    videoRepository.mVideoList.clear();
                    while (cursorQuery.moveToNext()) {
                        List list = videoRepository.mVideoList;
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(1);
                        long j3 = cursorQuery.getLong(2);
                        String string = cursorQuery.getString(3);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        VideoItem videoItem = new VideoItem(j, j2, j3, string, cursorQuery.getLong(4), cursorQuery.getLong(5));
                        hnp.a("VideoRepository", videoItem.toString());
                        list.add(videoItem);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(videoRepository.mVideoList);
                    arrayList.addAll(videoRepository.mGifList);
                    if (arrayList.size() > 1) {
                        CollectionsKt.sortWith(arrayList, new a());
                    }
                    videoRepository.l().postValue(arrayList);
                }
            } catch (Exception e) {
                hnp.b("VideoRepository", "[scanVideoList]--> exception: " + e.getMessage());
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoRepository$scanVideoList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
