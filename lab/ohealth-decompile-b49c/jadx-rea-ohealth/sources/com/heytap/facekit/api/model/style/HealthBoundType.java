package com.heytap.facekit.api.model.style;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/facekit/api/model/style/HealthBoundType;", "", "Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;", "attribute", "", "aodPicKey", "<init>", "(Ljava/lang/String;ILcom/heytap/facekit/converter/type/WatchFaceAttributeType;Ljava/lang/String;)V", "Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;", "getAttribute$lib_face_kit_release", "()Lcom/heytap/facekit/converter/type/WatchFaceAttributeType;", "Ljava/lang/String;", "getAodPicKey$lib_face_kit_release", "()Ljava/lang/String;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "STEP", "WORKOUT", "DURATION", "KCAL", "STRESS", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public enum HealthBoundType {
    STEP(WatchFaceAttributeType.STEP_PERCENT, "STEP_PERCENT"),
    WORKOUT(WatchFaceAttributeType.SPORT_TIMES_PERCENT, "SPORT_TIMES_PERCENT"),
    DURATION(WatchFaceAttributeType.SPORT_DURATION_PERCENT, "SPORT_DURATION_PERCENT"),
    KCAL(WatchFaceAttributeType.CALORIES_PERCENT, "CALORIES_PERCENT"),
    STRESS(WatchFaceAttributeType.STRESS_PERCENT, "STRESS_PERCENT");


    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String aodPicKey;

    @NotNull
    private final WatchFaceAttributeType attribute;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/facekit/api/model/style/HealthBoundType$a;", "", "<init>", "()V", "", "value", "Lcom/heytap/facekit/api/model/style/HealthBoundType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/facekit/api/model/style/HealthBoundType;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHealthBindingSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthBindingSpec.kt\ncom/heytap/facekit/api/model/style/HealthBoundType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,108:1\n1282#2,2:109\n1282#2,2:111\n*S KotlinDebug\n*F\n+ 1 HealthBindingSpec.kt\ncom/heytap/facekit/api/model/style/HealthBoundType$Companion\n*L\n44#1:109,2\n48#1:111,2\n*E\n"})
    /* renamed from: com.heytap.facekit.api.model.style.HealthBoundType$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final HealthBoundType a(int value) {
            for (HealthBoundType healthBoundType : HealthBoundType.values()) {
                if (healthBoundType.getAttribute().getValue() == value) {
                    return healthBoundType;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    HealthBoundType(WatchFaceAttributeType watchFaceAttributeType, String str) {
        this.attribute = watchFaceAttributeType;
        this.aodPicKey = str;
    }

    @NotNull
    /* renamed from: getAodPicKey$lib_face_kit_release, reason: from getter */
    public final String getAodPicKey() {
        return this.aodPicKey;
    }

    @NotNull
    /* renamed from: getAttribute$lib_face_kit_release, reason: from getter */
    public final WatchFaceAttributeType getAttribute() {
        return this.attribute;
    }
}
