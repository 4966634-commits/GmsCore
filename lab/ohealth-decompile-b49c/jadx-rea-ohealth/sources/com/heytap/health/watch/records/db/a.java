package com.heytap.health.watch.records.db;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.xpl;
import com.oplus.aiunit.vision.yig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watch/records/db/a;", "Lcom/oplus/aiunit/vision/yig;", "<init>", "()V", "", "uniqueFlag", "", "pageSize", TypedValues.CycleType.S_WAVE_OFFSET, "", "Lcom/oplus/aiunit/vision/gjg;", "e", "(Ljava/lang/String;II)Ljava/util/List;", "", "fileId", "c", "(Ljava/lang/String;J)Lcom/oplus/aiunit/vision/gjg;", "record", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/gjg;)V", "b", "(Ljava/lang/String;J)V", "delete", "(Ljava/lang/String;)V", "Lkotlin/Lazy;", "f", "()Lcom/oplus/aiunit/vision/yig;", "mRecordFileDao", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a implements yig {

    @NotNull
    public static final a a = new a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mRecordFileDao = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zig
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return com.heytap.health.watch.records.db.a.g();
        }
    });

    public static final yig g() {
        return RecordFileDatabase.INSTANCE.a().g();
    }

    @Override // com.oplus.aiunit.vision.yig
    public void a(@NotNull RecordFileDbBean record) {
        Intrinsics.checkNotNullParameter(record, "record");
        a4h.a("RecordFileDaoImpl", "insert record " + record);
        record.q(xpl.a.a(record.getUniqueFlag()));
        yig yigVarF = f();
        if (yigVarF != null) {
            yigVarF.a(record);
        }
    }

    @Override // com.oplus.aiunit.vision.yig
    public void b(@NotNull String uniqueFlag, long fileId) {
        Intrinsics.checkNotNullParameter(uniqueFlag, "uniqueFlag");
        a4h.a("RecordFileDaoImpl", "delete fileId " + fileId);
        yig yigVarF = f();
        if (yigVarF != null) {
            yigVarF.b(xpl.a.a(uniqueFlag), fileId);
        }
    }

    @Override // com.oplus.aiunit.vision.yig
    @Nullable
    public RecordFileDbBean c(@NotNull String uniqueFlag, long fileId) {
        Intrinsics.checkNotNullParameter(uniqueFlag, "uniqueFlag");
        a4h.a("RecordFileDaoImpl", "query fileId " + fileId);
        yig yigVarF = f();
        if (yigVarF != null) {
            return yigVarF.c(xpl.a.a(uniqueFlag), fileId);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.yig
    public void delete(@NotNull String uniqueFlag) {
        Intrinsics.checkNotNullParameter(uniqueFlag, "uniqueFlag");
        a4h.a("RecordFileDaoImpl", "delete");
        yig yigVarF = f();
        if (yigVarF != null) {
            yigVarF.delete(xpl.a.a(uniqueFlag));
        }
    }

    @Override // com.oplus.aiunit.vision.yig
    @Nullable
    public List<RecordFileDbBean> e(@NotNull String uniqueFlag, int pageSize, int offset) {
        Intrinsics.checkNotNullParameter(uniqueFlag, "uniqueFlag");
        a4h.a("RecordFileDaoImpl", "query pageSize " + pageSize + " offset " + offset);
        yig yigVarF = f();
        if (yigVarF != null) {
            return yigVarF.e(xpl.a.a(uniqueFlag), pageSize, offset);
        }
        return null;
    }

    public final yig f() {
        return (yig) mRecordFileDao.getValue();
    }
}
