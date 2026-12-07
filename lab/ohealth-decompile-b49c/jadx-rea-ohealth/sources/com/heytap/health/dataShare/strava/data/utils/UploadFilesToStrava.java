package com.heytap.health.dataShare.strava.data.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.C;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.strava.data.StravaApiService;
import com.heytap.health.dataShare.strava.data.rsp.UploadRsp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import java.io.File;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/utils/UploadFilesToStrava;", "", "<init>", "()V", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class UploadFilesToStrava {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FIT = "fit";

    @NotNull
    private static final String TAG = "ST_UploadFilesToStrava";

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/utils/UploadFilesToStrava$Companion;", "", "<init>", "()V", "TAG", "", "FIT", "uploadFiles", "", "accessToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadData", "file", "Ljava/io/File;", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkUploadStatus", "uploadRsp", "Lcom/heytap/health/dataShare/strava/data/rsp/UploadRsp;", "(Lcom/heytap/health/dataShare/strava/data/rsp/UploadRsp;Ljava/lang/String;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSportType", "sportMode", "", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUploadFilesToStrava.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UploadFilesToStrava.kt\ncom/heytap/health/dataShare/strava/data/utils/UploadFilesToStrava$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,212:1\n13472#2,2:213\n*S KotlinDebug\n*F\n+ 1 UploadFilesToStrava.kt\ncom/heytap/health/dataShare/strava/data/utils/UploadFilesToStrava$Companion\n*L\n41#1:213,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object checkUploadStatus(UploadRsp uploadRsp, String str, File file, Continuation<? super Unit> continuation) {
            UploadFilesToStrava$Companion$checkUploadStatus$1 uploadFilesToStrava$Companion$checkUploadStatus$1;
            if (continuation instanceof UploadFilesToStrava$Companion$checkUploadStatus$1) {
                uploadFilesToStrava$Companion$checkUploadStatus$1 = (UploadFilesToStrava$Companion$checkUploadStatus$1) continuation;
                int i = uploadFilesToStrava$Companion$checkUploadStatus$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    uploadFilesToStrava$Companion$checkUploadStatus$1.label = i - Integer.MIN_VALUE;
                } else {
                    uploadFilesToStrava$Companion$checkUploadStatus$1 = new UploadFilesToStrava$Companion$checkUploadStatus$1(this, continuation);
                }
            }
            Object objCheckUploadStatus = uploadFilesToStrava$Companion$checkUploadStatus$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = uploadFilesToStrava$Companion$checkUploadStatus$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCheckUploadStatus);
                uploadFilesToStrava$Companion$checkUploadStatus$1.L$0 = SpillingKt.nullOutSpilledVariable(uploadRsp);
                uploadFilesToStrava$Companion$checkUploadStatus$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                uploadFilesToStrava$Companion$checkUploadStatus$1.L$2 = file;
                uploadFilesToStrava$Companion$checkUploadStatus$1.label = 1;
                objCheckUploadStatus = ((StravaApiService) k3h.g(StravaApiService.class)).checkUploadStatus(uploadRsp.getIdStr(), "Bearer " + str, uploadFilesToStrava$Companion$checkUploadStatus$1);
                if (objCheckUploadStatus == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) uploadFilesToStrava$Companion$checkUploadStatus$1.L$2;
                ResultKt.throwOnFailure(objCheckUploadStatus);
            }
            UploadRsp uploadRsp2 = (UploadRsp) objCheckUploadStatus;
            f2b.c(UploadFilesToStrava.TAG, "checkUploadStatusRsp:" + uploadRsp2);
            if (uploadRsp2 != null) {
                String error = uploadRsp2.getError();
                if (error == null || error.length() == 0 || StringsKt.contains$default((CharSequence) uploadRsp2.getError(), (CharSequence) "duplicate", false, 2, (Object) null)) {
                    f2b.o(UploadFilesToStrava.TAG, "check successful, id:" + uploadRsp2.getId() + ", external id:" + uploadRsp2.getExternalId() + ", status:" + uploadRsp2.getStatus());
                } else {
                    f2b.o(UploadFilesToStrava.TAG, "check failure, id:" + uploadRsp2.getId() + ", external id:" + uploadRsp2.getExternalId() + ", status:" + uploadRsp2.getStatus());
                }
                file.delete();
            }
            return Unit.INSTANCE;
        }

        private final String getSportType(int sportMode) {
            if (sportMode == 1) {
                return "Walk";
            }
            if (sportMode == 2) {
                return "Run";
            }
            if (sportMode == 3) {
                return "Ride";
            }
            if (sportMode == 7) {
                return "Swim";
            }
            if (sportMode == 8) {
                return "Golf";
            }
            if (sportMode == 21 || sportMode == 22) {
                return "Run";
            }
            if (sportMode == 610) {
                return "Tennis";
            }
            if (sportMode == 611) {
                return "Soccer";
            }
            switch (sportMode) {
                case 10:
                    break;
                case 12:
                    break;
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                    break;
                case 19:
                    break;
                case 37:
                    break;
                case 127:
                    break;
                case 506:
                    break;
                case 608:
                    break;
                case 704:
                    break;
                case 705:
                    break;
                case SURFING_VALUE:
                    break;
                case SAILBOAT_VALUE:
                    break;
                case CANOE_AND_KAYAK_VALUE:
                    break;
                case ROWING_VALUE:
                    break;
                case 906:
                    break;
                case PLAYGROUND_RUN_VALUE:
                    break;
                default:
                    switch (sportMode) {
                        case 31:
                            break;
                        case 32:
                            break;
                        case 33:
                            break;
                        case 34:
                            break;
                        default:
                            switch (sportMode) {
                                case 40:
                                    break;
                                case 41:
                                    break;
                                case 42:
                                    break;
                                case 43:
                                case 44:
                                    break;
                                default:
                                    switch (sportMode) {
                                        default:
                                            switch (sportMode) {
                                                case 310:
                                                    break;
                                                case 311:
                                                    break;
                                                case 312:
                                                case 313:
                                                    break;
                                                default:
                                                    switch (sportMode) {
                                                    }
                                            }
                                        case 301:
                                        case 302:
                                        case 303:
                                        case 304:
                                        case 305:
                                        case 306:
                                        case 307:
                                        case 308:
                                            return "Yoga";
                                    }
                            }
                    }
            }
            return "Yoga";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x01b4, code lost:
        
            if (checkUploadStatus(r1, r2, r4, r5) != r6) goto L47;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object uploadData(File file, String str, Continuation<? super Unit> continuation) {
            UploadFilesToStrava$Companion$uploadData$1 uploadFilesToStrava$Companion$uploadData$1;
            File file2;
            UploadRsp uploadRsp;
            File file3 = file;
            String str2 = str;
            if (continuation instanceof UploadFilesToStrava$Companion$uploadData$1) {
                uploadFilesToStrava$Companion$uploadData$1 = (UploadFilesToStrava$Companion$uploadData$1) continuation;
                int i = uploadFilesToStrava$Companion$uploadData$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    uploadFilesToStrava$Companion$uploadData$1.label = i - Integer.MIN_VALUE;
                } else {
                    uploadFilesToStrava$Companion$uploadData$1 = new UploadFilesToStrava$Companion$uploadData$1(this, continuation);
                }
            }
            Object objUploads = uploadFilesToStrava$Companion$uploadData$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = uploadFilesToStrava$Companion$uploadData$1.label;
            try {
            } catch (Exception e) {
                f2b.g(UploadFilesToStrava.TAG, "upload file e:" + ExceptionsKt.stackTraceToString(e));
            }
            if (i2 == 0) {
                ResultKt.throwOnFailure(objUploads);
                uploadFilesToStrava$Companion$uploadData$1.L$0 = file3;
                uploadFilesToStrava$Companion$uploadData$1.L$1 = str2;
                uploadFilesToStrava$Companion$uploadData$1.label = 1;
                objUploads = ((StravaApiService) k3h.g(StravaApiService.class)).uploads(new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart("file", file3.getName(), RequestBody.INSTANCE.create(file3, MediaType.INSTANCE.parse(FileSyncModel.streamMime))).addFormDataPart("sport_type", getSportType((int) Double.parseDouble((String) StringsKt.split$default((CharSequence) FilesKt.getNameWithoutExtension(file3), new String[]{"_"}, false, 0, 6, (Object) null).get(0)))).addFormDataPart(DBTableConstants.DBHealthOriginDataTable.DATA_TYPE, UploadFilesToStrava.FIT).addFormDataPart("external_id", FilesKt.getNameWithoutExtension(file3)).addFormDataPart("trainer", "0").addFormDataPart("commute", "0").build(), "Bearer " + str2, uploadFilesToStrava$Companion$uploadData$1);
                if (objUploads == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                String str3 = (String) uploadFilesToStrava$Companion$uploadData$1.L$1;
                File file4 = (File) uploadFilesToStrava$Companion$uploadData$1.L$0;
                ResultKt.throwOnFailure(objUploads);
                str2 = str3;
                file3 = file4;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objUploads);
                    return Unit.INSTANCE;
                }
                uploadRsp = (UploadRsp) uploadFilesToStrava$Companion$uploadData$1.L$2;
                str2 = (String) uploadFilesToStrava$Companion$uploadData$1.L$1;
                file2 = (File) uploadFilesToStrava$Companion$uploadData$1.L$0;
                ResultKt.throwOnFailure(objUploads);
                uploadFilesToStrava$Companion$uploadData$1.L$0 = SpillingKt.nullOutSpilledVariable(file2);
                uploadFilesToStrava$Companion$uploadData$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                uploadFilesToStrava$Companion$uploadData$1.L$2 = SpillingKt.nullOutSpilledVariable(uploadRsp);
                uploadFilesToStrava$Companion$uploadData$1.label = 3;
            }
            UploadRsp uploadRsp2 = (UploadRsp) objUploads;
            f2b.c(UploadFilesToStrava.TAG, "uploadRsp:" + uploadRsp2);
            if (uploadRsp2 != null) {
                String error = uploadRsp2.getError();
                if (error != null && error.length() != 0) {
                    f2b.o(UploadFilesToStrava.TAG, "upload failure, id:" + uploadRsp2.getId() + ", external id:" + uploadRsp2.getExternalId() + ", status:" + uploadRsp2.getStatus());
                }
                f2b.o(UploadFilesToStrava.TAG, "upload successful, id:" + uploadRsp2.getId() + ", external id:" + uploadRsp2.getExternalId());
                uploadFilesToStrava$Companion$uploadData$1.L$0 = file3;
                uploadFilesToStrava$Companion$uploadData$1.L$1 = str2;
                uploadFilesToStrava$Companion$uploadData$1.L$2 = uploadRsp2;
                uploadFilesToStrava$Companion$uploadData$1.label = 2;
                if (DelayKt.delay(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, uploadFilesToStrava$Companion$uploadData$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file2 = file3;
                uploadRsp = uploadRsp2;
                uploadFilesToStrava$Companion$uploadData$1.L$0 = SpillingKt.nullOutSpilledVariable(file2);
                uploadFilesToStrava$Companion$uploadData$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                uploadFilesToStrava$Companion$uploadData$1.L$2 = SpillingKt.nullOutSpilledVariable(uploadRsp);
                uploadFilesToStrava$Companion$uploadData$1.label = 3;
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x017e -> B:30:0x0116). Please report as a decompilation issue!!! */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object uploadFiles(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
            UploadFilesToStrava$Companion$uploadFiles$1 uploadFilesToStrava$Companion$uploadFiles$1;
            String str2;
            File file;
            int i;
            File[] fileArr;
            File[] fileArr2;
            int length;
            String str3;
            int i2;
            int i3;
            int i4;
            int i5;
            char c;
            String str4;
            if (continuation instanceof UploadFilesToStrava$Companion$uploadFiles$1) {
                uploadFilesToStrava$Companion$uploadFiles$1 = (UploadFilesToStrava$Companion$uploadFiles$1) continuation;
                int i6 = uploadFilesToStrava$Companion$uploadFiles$1.label;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    uploadFilesToStrava$Companion$uploadFiles$1.label = i6 - Integer.MIN_VALUE;
                } else {
                    uploadFilesToStrava$Companion$uploadFiles$1 = new UploadFilesToStrava$Companion$uploadFiles$1(this, continuation);
                }
            }
            Object obj = uploadFilesToStrava$Companion$uploadFiles$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = uploadFilesToStrava$Companion$uploadFiles$1.label;
            int i8 = 1;
            int i9 = 0;
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                String str5 = jf8.b().getFilesDir().getAbsolutePath() + "/fits";
                File file2 = new File(str5);
                if (file2.exists()) {
                    File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles != null) {
                        str2 = str5;
                        file = file2;
                        i = 0;
                        fileArr = fileArrListFiles;
                        fileArr2 = fileArr;
                        length = fileArrListFiles.length;
                        str3 = str;
                        i2 = 0;
                        i3 = 0;
                        if (i2 < length) {
                        }
                    }
                } else {
                    Boxing.boxBoolean(file2.mkdirs());
                }
                return Unit.INSTANCE;
            }
            if (i7 == 1) {
                length = uploadFilesToStrava$Companion$uploadFiles$1.I$3;
                i2 = uploadFilesToStrava$Companion$uploadFiles$1.I$2;
                i3 = uploadFilesToStrava$Companion$uploadFiles$1.I$1;
                i = uploadFilesToStrava$Companion$uploadFiles$1.I$0;
                fileArr = (File[]) uploadFilesToStrava$Companion$uploadFiles$1.L$4;
                fileArr2 = (File[]) uploadFilesToStrava$Companion$uploadFiles$1.L$3;
                file = (File) uploadFilesToStrava$Companion$uploadFiles$1.L$2;
                str2 = (String) uploadFilesToStrava$Companion$uploadFiles$1.L$1;
                str4 = (String) uploadFilesToStrava$Companion$uploadFiles$1.L$0;
                ResultKt.throwOnFailure(obj);
                i4 = 1;
                i5 = 0;
                c = 2;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                length = uploadFilesToStrava$Companion$uploadFiles$1.I$3;
                i2 = uploadFilesToStrava$Companion$uploadFiles$1.I$2;
                i3 = uploadFilesToStrava$Companion$uploadFiles$1.I$1;
                i = uploadFilesToStrava$Companion$uploadFiles$1.I$0;
                fileArr = (File[]) uploadFilesToStrava$Companion$uploadFiles$1.L$4;
                fileArr2 = (File[]) uploadFilesToStrava$Companion$uploadFiles$1.L$3;
                file = (File) uploadFilesToStrava$Companion$uploadFiles$1.L$2;
                str2 = (String) uploadFilesToStrava$Companion$uploadFiles$1.L$1;
                str4 = (String) uploadFilesToStrava$Companion$uploadFiles$1.L$0;
                ResultKt.throwOnFailure(obj);
                i4 = 1;
                i5 = 0;
                c = 2;
            }
            str3 = str4;
            i2++;
            i9 = i5;
            i8 = i4;
            if (i2 < length) {
                File file3 = fileArr[i2];
                if (file3.isDirectory()) {
                    Companion companion = UploadFilesToStrava.INSTANCE;
                    uploadFilesToStrava$Companion$uploadFiles$1.L$0 = str3;
                    uploadFilesToStrava$Companion$uploadFiles$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    uploadFilesToStrava$Companion$uploadFiles$1.L$2 = SpillingKt.nullOutSpilledVariable(file);
                    uploadFilesToStrava$Companion$uploadFiles$1.L$3 = SpillingKt.nullOutSpilledVariable(fileArr2);
                    uploadFilesToStrava$Companion$uploadFiles$1.L$4 = fileArr;
                    uploadFilesToStrava$Companion$uploadFiles$1.L$5 = SpillingKt.nullOutSpilledVariable(file3);
                    uploadFilesToStrava$Companion$uploadFiles$1.L$6 = SpillingKt.nullOutSpilledVariable(file3);
                    uploadFilesToStrava$Companion$uploadFiles$1.I$0 = i;
                    uploadFilesToStrava$Companion$uploadFiles$1.I$1 = i3;
                    uploadFilesToStrava$Companion$uploadFiles$1.I$2 = i2;
                    uploadFilesToStrava$Companion$uploadFiles$1.I$3 = length;
                    uploadFilesToStrava$Companion$uploadFiles$1.I$4 = i9;
                    uploadFilesToStrava$Companion$uploadFiles$1.label = i8;
                    if (companion.uploadFiles(str3, uploadFilesToStrava$Companion$uploadFiles$1) != coroutine_suspended) {
                        str4 = str3;
                        i4 = i8;
                        i5 = i9;
                        c = 2;
                        str3 = str4;
                        i2++;
                        i9 = i5;
                        i8 = i4;
                    }
                    return coroutine_suspended;
                }
                String name = file3.getName();
                i4 = i8;
                long length2 = file3.length();
                StringBuilder sb = new StringBuilder();
                File[] fileArr3 = fileArr2;
                sb.append("file:");
                sb.append(name);
                sb.append(", bytes:");
                sb.append(length2);
                f2b.o(UploadFilesToStrava.TAG, sb.toString());
                Companion companion2 = UploadFilesToStrava.INSTANCE;
                Intrinsics.checkNotNull(file3);
                uploadFilesToStrava$Companion$uploadFiles$1.L$0 = str3;
                uploadFilesToStrava$Companion$uploadFiles$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                uploadFilesToStrava$Companion$uploadFiles$1.L$2 = SpillingKt.nullOutSpilledVariable(file);
                uploadFilesToStrava$Companion$uploadFiles$1.L$3 = SpillingKt.nullOutSpilledVariable(fileArr3);
                uploadFilesToStrava$Companion$uploadFiles$1.L$4 = fileArr;
                uploadFilesToStrava$Companion$uploadFiles$1.L$5 = SpillingKt.nullOutSpilledVariable(file3);
                uploadFilesToStrava$Companion$uploadFiles$1.L$6 = SpillingKt.nullOutSpilledVariable(file3);
                uploadFilesToStrava$Companion$uploadFiles$1.I$0 = i;
                uploadFilesToStrava$Companion$uploadFiles$1.I$1 = i3;
                uploadFilesToStrava$Companion$uploadFiles$1.I$2 = i2;
                uploadFilesToStrava$Companion$uploadFiles$1.I$3 = length;
                i5 = 0;
                uploadFilesToStrava$Companion$uploadFiles$1.I$4 = 0;
                c = 2;
                uploadFilesToStrava$Companion$uploadFiles$1.label = 2;
                if (companion2.uploadData(file3, str3, uploadFilesToStrava$Companion$uploadFiles$1) != coroutine_suspended) {
                    str4 = str3;
                    fileArr2 = fileArr3;
                    str3 = str4;
                    i2++;
                    i9 = i5;
                    i8 = i4;
                }
                return coroutine_suspended;
                if (i2 < length) {
                }
            }
            return Unit.INSTANCE;
        }

        private Companion() {
        }
    }
}
