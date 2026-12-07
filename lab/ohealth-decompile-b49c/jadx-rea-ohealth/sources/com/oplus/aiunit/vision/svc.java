package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/svc;", "", "<init>", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/svc$a;", "Lcom/oplus/aiunit/vision/svc$b;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class svc {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/svc$a;", "Lcom/oplus/aiunit/vision/svc;", "Landroidx/compose/ui/unit/Dp;", "minSize", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "()F", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends svc {
        public static final int b = 0;

        /* renamed from: a, reason: from kotlin metadata */
        public final float minSize;

        public /* synthetic */ a(float f, DefaultConstructorMarker defaultConstructorMarker) {
            this(f);
        }

        /* renamed from: a, reason: from getter */
        public final float getMinSize() {
            return this.minSize;
        }

        public a(float f) {
            super(null);
            this.minSize = f;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/svc$b;", "Lcom/oplus/aiunit/vision/svc;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", DBDataCollection.COUNT, "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends svc {

        /* renamed from: a, reason: from kotlin metadata */
        public final int count;

        /* renamed from: a, reason: from getter */
        public final int getCount() {
            return this.count;
        }
    }

    public /* synthetic */ svc(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public svc() {
    }
}
