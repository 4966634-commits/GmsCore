package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteStatement;
import com.oplus.aiunit.vision.gxa;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/db/LivePhotoRecordDao_Impl;", "Lcom/oplus/aiunit/vision/gxa;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/db/LivePhotoRecord;", "b", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfLivePhotoRecord", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "c", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__deleteAdapterOfLivePhotoRecord", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class LivePhotoRecordDao_Impl implements gxa {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<LivePhotoRecord> __insertAdapterOfLivePhotoRecord;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<LivePhotoRecord> __deleteAdapterOfLivePhotoRecord;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/db/LivePhotoRecordDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.LivePhotoRecordDao_Impl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        public Companion() {
        }
    }

    public LivePhotoRecordDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfLivePhotoRecord = new EntityInsertAdapter<LivePhotoRecord>() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.LivePhotoRecordDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, LivePhotoRecord entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String deviceFlag = entity.deviceFlag;
                Intrinsics.checkNotNullExpressionValue(deviceFlag, "deviceFlag");
                statement.mo4747bindText(1, deviceFlag);
                String imgId = entity.imgId;
                Intrinsics.checkNotNullExpressionValue(imgId, "imgId");
                statement.mo4747bindText(2, imgId);
                String styleId = entity.styleId;
                Intrinsics.checkNotNullExpressionValue(styleId, "styleId");
                statement.mo4747bindText(3, styleId);
                String str = entity.imgPath;
                if (str == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, str);
                }
                String str2 = entity.videoPath;
                if (str2 == null) {
                    statement.mo4746bindNull(5);
                } else {
                    statement.mo4747bindText(5, str2);
                }
                String str3 = entity.extraInfo;
                if (str3 == null) {
                    statement.mo4746bindNull(6);
                } else {
                    statement.mo4747bindText(6, str3);
                }
                statement.mo4745bindLong(7, entity.taskStatus);
                statement.mo4745bindLong(8, entity.taskId);
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `LivePhotoRecord` (`device_flag`,`img_id`,`style_id`,`imgPath`,`videoPath`,`extraInfo`,`taskStatus`,`taskId`) VALUES (?,?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfLivePhotoRecord = new EntityDeleteOrUpdateAdapter<LivePhotoRecord>() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.LivePhotoRecordDao_Impl.2
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, LivePhotoRecord entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String deviceFlag = entity.deviceFlag;
                Intrinsics.checkNotNullExpressionValue(deviceFlag, "deviceFlag");
                statement.mo4747bindText(1, deviceFlag);
                String imgId = entity.imgId;
                Intrinsics.checkNotNullExpressionValue(imgId, "imgId");
                statement.mo4747bindText(2, imgId);
                String styleId = entity.styleId;
                Intrinsics.checkNotNullExpressionValue(styleId, "styleId");
                statement.mo4747bindText(3, styleId);
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "DELETE FROM `LivePhotoRecord` WHERE `device_flag` = ? AND `img_id` = ? AND `style_id` = ?";
            }
        };
    }
}
