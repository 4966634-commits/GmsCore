package com.google.android.libraries.wear.companion.watchfaces.model;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.watchfaces.DefaultWatchFaceInfo;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceEditingRequest;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceFlavor;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.common.base.Optional;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0003123J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\rH&J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0005H&J\u0018\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H&J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\rH&J\u0018\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010#\u001a\u00020$H&J&\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00032\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020$H&J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020&0\u00032\u0006\u0010'\u001a\u00020$H&J,\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00162\u0006\u0010'\u001a\u00020$2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00042\u0006\u0010(\u001a\u00020)H&J\u0010\u00100\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020$H&R&\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001e\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\tR\u001e\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00100\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\tR\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00064À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", "", "watchFaces", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;", "getWatchFaces$annotations", "()V", "getWatchFaces", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "availableWatchFaces", "getAvailableWatchFaces", "favoriteWatchFaces", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "getFavoriteWatchFaces", "activeWatchFace", "Lcom/google/common/base/Optional;", "getActiveWatchFace", "watchFaceEditingRequests", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFaceEditingRequest;", "getWatchFaceEditingRequests", "defaultWatchFace", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/companion/watchfaces/DefaultWatchFaceInfo;", "getDefaultWatchFace", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "selectFavoriteWatchFace", "", "favoriteWatchFace", "addFavoriteWatchFace", "watchFace", "flavor", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFaceFlavor;", "removeFavoriteWatchFace", "moveFavoriteWatchFaceToPosition", "position", "", "selectPhotos", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus;", "favoriteId", "photoSupportType", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "numSelectedPhotos", "getSyncedPhotos", "saveCombinedPhotos", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "photoInfos", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "discardIntermediatePhotos", "PhotosStatus", "PhotoInfo", "PhotoFailureReason", "java.com.google.android.libraries.wear.companion.watchfaces.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface WatchFacesModel {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoFailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "UNSUPPORTED", "OVER_STORAGE_LIMIT", "INVALID_COUNT_PHOTO_SELECTION", "UNKNOWN", "java.com.google.android.libraries.wear.companion.watchfaces.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class PhotoFailureReason {
        public static final PhotoFailureReason INVALID_COUNT_PHOTO_SELECTION;
        public static final PhotoFailureReason OVER_STORAGE_LIMIT;
        public static final PhotoFailureReason UNKNOWN;
        public static final PhotoFailureReason UNSUPPORTED;
        private static final /* synthetic */ PhotoFailureReason[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            PhotoFailureReason photoFailureReason = new PhotoFailureReason("UNSUPPORTED", 0);
            UNSUPPORTED = photoFailureReason;
            PhotoFailureReason photoFailureReason2 = new PhotoFailureReason("OVER_STORAGE_LIMIT", 1);
            OVER_STORAGE_LIMIT = photoFailureReason2;
            PhotoFailureReason photoFailureReason3 = new PhotoFailureReason("INVALID_COUNT_PHOTO_SELECTION", 2);
            INVALID_COUNT_PHOTO_SELECTION = photoFailureReason3;
            PhotoFailureReason photoFailureReason4 = new PhotoFailureReason("UNKNOWN", 3);
            UNKNOWN = photoFailureReason4;
            PhotoFailureReason[] photoFailureReasonArr = {photoFailureReason, photoFailureReason2, photoFailureReason3, photoFailureReason4};
            zza = photoFailureReasonArr;
            zzb = EnumEntriesKt.enumEntries(photoFailureReasonArr);
        }

        private PhotoFailureReason(String str, int i) {
        }

        public static EnumEntries<PhotoFailureReason> getEntries() {
            return zzb;
        }

        public static PhotoFailureReason valueOf(String str) {
            return (PhotoFailureReason) Enum.valueOf(PhotoFailureReason.class, str);
        }

        public static PhotoFailureReason[] values() {
            return (PhotoFailureReason[]) zza.clone();
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "", "photoId", "", "photo", "Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "<init>", "(Ljava/lang/String;Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;)V", "getPhotoId", "()Ljava/lang/String;", "getPhoto", "()Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.watchfaces.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PhotoInfo {

        /* renamed from: zza, reason: from toString */
        private final String photoId;

        /* renamed from: zzb, reason: from toString */
        private final RecyclableDrawable photo;

        public PhotoInfo(String photoId, RecyclableDrawable photo) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            Intrinsics.checkNotNullParameter(photo, "photo");
            this.photoId = photoId;
            this.photo = photo;
        }

        public static /* synthetic */ PhotoInfo copy$default(PhotoInfo photoInfo, String str, RecyclableDrawable recyclableDrawable, int i, Object obj) {
            if ((i & 1) != 0) {
                str = photoInfo.photoId;
            }
            if ((i & 2) != 0) {
                recyclableDrawable = photoInfo.photo;
            }
            return photoInfo.copy(str, recyclableDrawable);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPhotoId() {
            return this.photoId;
        }

        /* renamed from: component2, reason: from getter */
        public final RecyclableDrawable getPhoto() {
            return this.photo;
        }

        public final PhotoInfo copy(String photoId, RecyclableDrawable photo) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            Intrinsics.checkNotNullParameter(photo, "photo");
            return new PhotoInfo(photoId, photo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhotoInfo)) {
                return false;
            }
            PhotoInfo photoInfo = (PhotoInfo) other;
            return Intrinsics.areEqual(this.photoId, photoInfo.photoId) && Intrinsics.areEqual(this.photo, photoInfo.photo);
        }

        public final RecyclableDrawable getPhoto() {
            return this.photo;
        }

        public final String getPhotoId() {
            return this.photoId;
        }

        public int hashCode() {
            return (this.photoId.hashCode() * 31) + this.photo.hashCode();
        }

        public String toString() {
            String str = this.photoId;
            int length = String.valueOf(str).length();
            RecyclableDrawable recyclableDrawable = this.photo;
            StringBuilder sb = new StringBuilder(length + 26 + String.valueOf(recyclableDrawable).length() + 1);
            sb.append("PhotoInfo(photoId=");
            sb.append(str);
            sb.append(", photo=");
            sb.append(recyclableDrawable);
            sb.append(")");
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus;", "", "<init>", "()V", "NotStarted", zzfgp.zzc, "PhotosResult", "Failure", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus$Failure;", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus$InProgress;", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus$NotStarted;", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus$PhotosResult;", "java.com.google.android.libraries.wear.companion.watchfaces.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class PhotosStatus {

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus$Failure;", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus;", "failureReason", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoFailureReason;", "<init>", "(Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoFailureReason;)V", "getFailureReason", "()Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoFailureReason;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watchfaces.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failure extends PhotosStatus {

            /* renamed from: zza, reason: from toString */
            private final PhotoFailureReason failureReason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(PhotoFailureReason failureReason) {
                super(null);
                Intrinsics.checkNotNullParameter(failureReason, "failureReason");
                this.failureReason = failureReason;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, PhotoFailureReason photoFailureReason, int i, Object obj) {
                if ((i & 1) != 0) {
                    photoFailureReason = failure.failureReason;
                }
                return failure.copy(photoFailureReason);
            }

            /* renamed from: component1, reason: from getter */
            public final PhotoFailureReason getFailureReason() {
                return this.failureReason;
            }

            public final Failure copy(PhotoFailureReason failureReason) {
                Intrinsics.checkNotNullParameter(failureReason, "failureReason");
                return new Failure(failureReason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && this.failureReason == ((Failure) other).failureReason;
            }

            public final PhotoFailureReason getFailureReason() {
                return this.failureReason;
            }

            public int hashCode() {
                return this.failureReason.hashCode();
            }

            public String toString() {
                PhotoFailureReason photoFailureReason = this.failureReason;
                StringBuilder sb = new StringBuilder(String.valueOf(photoFailureReason).length() + 23);
                sb.append("Failure(failureReason=");
                sb.append(photoFailureReason);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus$InProgress;", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watchfaces.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class InProgress extends PhotosStatus {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof InProgress);
            }

            public int hashCode() {
                return -1917417942;
            }

            public String toString() {
                return zzfgp.zzc;
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus$NotStarted;", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watchfaces.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotStarted extends PhotosStatus {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotStarted);
            }

            public int hashCode() {
                return 593965542;
            }

            public String toString() {
                return "NotStarted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus$PhotosResult;", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotosStatus;", "photos", "", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "<init>", "(Ljava/util/List;)V", "getPhotos", "()Ljava/util/List;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watchfaces.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PhotosResult extends PhotosStatus {

            /* renamed from: zza, reason: from toString */
            private final List photos;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PhotosResult(List<PhotoInfo> photos) {
                super(null);
                Intrinsics.checkNotNullParameter(photos, "photos");
                this.photos = photos;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PhotosResult copy$default(PhotosResult photosResult, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = photosResult.photos;
                }
                return photosResult.copy(list);
            }

            public final List<PhotoInfo> component1() {
                return this.photos;
            }

            public final PhotosResult copy(List<PhotoInfo> photos) {
                Intrinsics.checkNotNullParameter(photos, "photos");
                return new PhotosResult(photos);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PhotosResult) && Intrinsics.areEqual(this.photos, ((PhotosResult) other).photos);
            }

            public final List<PhotoInfo> getPhotos() {
                return this.photos;
            }

            public int hashCode() {
                return this.photos.hashCode();
            }

            public String toString() {
                List list = this.photos;
                StringBuilder sb = new StringBuilder(String.valueOf(list).length() + 21);
                sb.append("PhotosResult(photos=");
                sb.append(list);
                sb.append(")");
                return sb.toString();
            }
        }

        private PhotosStatus() {
            throw null;
        }

        public /* synthetic */ PhotosStatus(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Deprecated(message = "This API will be removed in Companion SDK 7.0.", replaceWith = @ReplaceWith(expression = "availableWatchFaces", imports = {}))
    static /* synthetic */ void getWatchFaces$annotations() {
    }

    void addFavoriteWatchFace(WatchFace watchFace);

    void addFavoriteWatchFace(WatchFace watchFace, WatchFaceFlavor flavor);

    void discardIntermediatePhotos(int favoriteId);

    ValueStream<Optional<FavoriteWatchFace>> getActiveWatchFace();

    ValueStream<List<WatchFace>> getAvailableWatchFaces();

    SingleValueStream<DefaultWatchFaceInfo> getDefaultWatchFace();

    ValueStream<List<FavoriteWatchFace>> getFavoriteWatchFaces();

    ValueStream<PhotosStatus> getSyncedPhotos(int favoriteId);

    ValueStream<WatchFaceEditingRequest> getWatchFaceEditingRequests();

    ValueStream<List<WatchFace>> getWatchFaces();

    void moveFavoriteWatchFaceToPosition(FavoriteWatchFace favoriteWatchFace, int position);

    void removeFavoriteWatchFace(FavoriteWatchFace favoriteWatchFace);

    SingleValueStream<SuccessOrFailure> saveCombinedPhotos(int favoriteId, List<PhotoInfo> photoInfos, LiveWatchFaceEditor.PhotoSupportType photoSupportType);

    void selectFavoriteWatchFace(FavoriteWatchFace favoriteWatchFace);

    ValueStream<PhotosStatus> selectPhotos(int favoriteId, LiveWatchFaceEditor.PhotoSupportType photoSupportType, int numSelectedPhotos);
}
