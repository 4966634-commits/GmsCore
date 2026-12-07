package com.heytap.facekit.converter.animation;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/heytap/facekit/converter/animation/AnimationFrameLister;", "", "<init>", "()V", "", "folder", "Lcom/heytap/facekit/converter/animation/AnimationFrameLister$a;", "c", "(Ljava/lang/String;)Lcom/heytap/facekit/converter/animation/AnimationFrameLister$a;", "lhs", "rhs", "", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "b", "Ljava/util/List;", "()Ljava/util/List;", "ACCEPTED_EXTENSIONS", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationFrameLister.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationFrameLister.kt\ncom/heytap/facekit/converter/animation/AnimationFrameLister\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n766#2:93\n857#2:94\n1747#2,3:95\n858#2:98\n*S KotlinDebug\n*F\n+ 1 AnimationFrameLister.kt\ncom/heytap/facekit/converter/animation/AnimationFrameLister\n*L\n42#1:93\n42#1:94\n43#1:95,3\n42#1:98\n*E\n"})
/* loaded from: classes8.dex */
public final class AnimationFrameLister {

    @NotNull
    public static final AnimationFrameLister a = new AnimationFrameLister();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> ACCEPTED_EXTENSIONS = CollectionsKt.listOf((Object[]) new String[]{".png", ".jpg", ".jpeg"});

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/heytap/facekit/converter/animation/AnimationFrameLister$a;", "", "", "", "paths", "errorMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.animation.AnimationFrameLister$a, reason: from toString */
    public static final /* data */ class ListResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> paths;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String errorMessage;

        public ListResult(@NotNull List<String> paths, @Nullable String str) {
            Intrinsics.checkNotNullParameter(paths, "paths");
            this.paths = paths;
            this.errorMessage = str;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final List<String> b() {
            return this.paths;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListResult)) {
                return false;
            }
            ListResult listResult = (ListResult) other;
            return Intrinsics.areEqual(this.paths, listResult.paths) && Intrinsics.areEqual(this.errorMessage, listResult.errorMessage);
        }

        public int hashCode() {
            int iHashCode = this.paths.hashCode() * 31;
            String str = this.errorMessage;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ListResult(paths=" + this.paths + ", errorMessage=" + this.errorMessage + ")";
        }
    }

    public static final int d(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    @NotNull
    public final List<String> b() {
        return ACCEPTED_EXTENSIONS;
    }

    @NotNull
    public final ListResult c(@NotNull String folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        try {
            List<String> listG = PlatformFileIO_androidKt.g(folder);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                String str = (String) obj;
                List<String> list = ACCEPTED_EXTENSIONS;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (StringsKt.endsWith(str, (String) it.next(), true)) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                final AnimationFrameLister$listFrames$sorted$1 animationFrameLister$listFrames$sorted$1 = new Function2<String, String, Integer>() { // from class: com.heytap.facekit.converter.animation.AnimationFrameLister$listFrames$sorted$1
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final Integer invoke(String lhs, String rhs) {
                        AnimationFrameLister animationFrameLister = AnimationFrameLister.a;
                        Intrinsics.checkNotNullExpressionValue(lhs, "lhs");
                        Intrinsics.checkNotNullExpressionValue(rhs, "rhs");
                        return Integer.valueOf(animationFrameLister.e(lhs, rhs) ? -1 : animationFrameLister.e(rhs, lhs) ? 1 : 0);
                    }
                };
                return new ListResult(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.ue0
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return AnimationFrameLister.d(animationFrameLister$listFrames$sorted$1, obj2, obj3);
                    }
                }), null);
            }
            return new ListResult(CollectionsKt.emptyList(), "目录中没有可用帧: " + folder);
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "目录不存在: " + folder;
            }
            return new ListResult(CollectionsKt.emptyList(), message);
        }
    }

    public final boolean e(@NotNull String lhs, @NotNull String rhs) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(lhs, '/', (String) null, 2, (Object) null);
        Locale locale = Locale.ROOT;
        String lowerCase = strSubstringAfterLast$default.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String lowerCase2 = StringsKt.substringAfterLast$default(rhs, '/', (String) null, 2, (Object) null).toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int i = 0;
        int i2 = 0;
        while (i < lowerCase.length() && i2 < lowerCase2.length()) {
            char cCharAt = lowerCase.charAt(i);
            char cCharAt2 = lowerCase2.charAt(i2);
            if (Character.isDigit(cCharAt) && Character.isDigit(cCharAt2)) {
                int i3 = i;
                while (i3 < lowerCase.length() && Character.isDigit(lowerCase.charAt(i3))) {
                    i3++;
                }
                int i4 = i2;
                while (i4 < lowerCase2.length() && Character.isDigit(lowerCase2.charAt(i4))) {
                    i4++;
                }
                String strSubstring = lowerCase.substring(i, i3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                int i5 = Integer.parseInt(strSubstring);
                String strSubstring2 = lowerCase2.substring(i2, i4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i6 = Integer.parseInt(strSubstring2);
                if (i5 != i6) {
                    return i5 < i6;
                }
                i = i3;
                i2 = i4;
            } else {
                if (cCharAt != cCharAt2) {
                    return cCharAt < cCharAt2;
                }
                i++;
                i2++;
            }
        }
        return lowerCase.length() < lowerCase2.length();
    }
}
