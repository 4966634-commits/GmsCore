package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ5\u0010\b\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/vq9;", "", "ResultT", "ReturnT", "Lcom/oplus/aiunit/vision/hy6;", "queryParams", "", "queryList", "b", "(Lcom/oplus/aiunit/vision/hy6;Ljava/util/List;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public interface vq9 {

    /* renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/vq9$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/vq9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/vq9;", "()Lcom/oplus/aiunit/vision/vq9;", "Default", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.vq9$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion b = new Companion();

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final vq9 Default = new C0578a();

        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J5\u0010\b\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/oplus/aiunit/vision/vq9$a$a", "Lcom/oplus/aiunit/vision/vq9;", "ResultT", "ReturnT", "Lcom/oplus/aiunit/vision/hy6;", "queryParams", "", "queryList", "b", "(Lcom/oplus/aiunit/vision/hy6;Ljava/util/List;)Ljava/lang/Object;", "", "defaultValue", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Object;)Ljava/util/List;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
        /* renamed from: com.oplus.aiunit.vision.vq9$a$a, reason: collision with other inner class name */
        public static final class C0578a implements vq9 {
            public final List<?> a(Object defaultValue) {
                if (defaultValue != null) {
                    return defaultValue instanceof List ? (List) defaultValue : CollectionsKt.listOf(defaultValue);
                }
                return null;
            }

            @Override // com.oplus.aiunit.vision.vq9
            @Nullable
            public <ResultT, ReturnT> ReturnT b(@NotNull EntityQueryParams queryParams, @Nullable List<? extends ResultT> queryList) {
                Intrinsics.checkParameterIsNotNull(queryParams, "queryParams");
                List<? extends ResultT> list = queryList;
                if (list == null || list.isEmpty()) {
                    queryList = (ReturnT) a(queryParams.getDefaultValue());
                }
                if (Intrinsics.areEqual(List.class, queryParams.j())) {
                    return (ReturnT) queryList;
                }
                if (queryList == null || queryList.isEmpty()) {
                    return null;
                }
                return (ReturnT) queryList.get(0);
            }
        }

        @NotNull
        public final vq9 a() {
            return Default;
        }
    }

    @Nullable
    <ResultT, ReturnT> ReturnT b(@NotNull EntityQueryParams queryParams, @Nullable List<? extends ResultT> queryList);
}
