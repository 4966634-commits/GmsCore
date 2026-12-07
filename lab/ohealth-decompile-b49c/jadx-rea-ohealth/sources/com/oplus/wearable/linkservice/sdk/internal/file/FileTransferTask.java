package com.oplus.wearable.linkservice.sdk.internal.file;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.im8;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.v6p;
import com.oplus.aiunit.vision.yn7;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes12.dex */
public class FileTransferTask implements Parcelable {
    public static final Parcelable.Creator<FileTransferTask> CREATOR = new a();
    public static final String ERROR_TASK_ID = null;
    public static final int ERROR_TRANSFER_ID = -1;
    private static final String TAG = "FileTransferTask";
    private boolean autoTransferWhenConnected;
    private int errorCode;
    private String fileName;
    private String filePath;
    private int fileTransferSize;
    private String finalSavePath;
    private boolean isReceiveTask;
    private boolean mChecked;
    private Uri mFileAndroidUri;
    private String nodeId;
    private int progress;
    private int serviceId;
    private State state;
    private String targetPath;
    private int transferId;
    private String uri;
    private String mTaskId = ERROR_TASK_ID;
    private byte[] md5 = null;
    private int fileSize = 0;
    private final Map<String, Object> mExtra = new ConcurrentHashMap();

    public enum State {
        DEFAULT,
        READY,
        TRANSFERING,
        PAUSED,
        CHECK,
        COMPLETE,
        CANCEL,
        FAILED
    }

    public class a implements Parcelable.Creator<FileTransferTask> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileTransferTask createFromParcel(Parcel parcel) {
            return new FileTransferTask(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FileTransferTask[] newArray(int i) {
            return new FileTransferTask[i];
        }
    }

    public FileTransferTask() {
    }

    public static FileTransferTask fromSendRequest(String str, String str2, int i, Uri uri, String str3, int i2, byte[] bArr, String str4) {
        FileTransferTask fileTransferTask = new FileTransferTask();
        fileTransferTask.setUri(str2);
        fileTransferTask.setFileName(str4);
        fileTransferTask.setFilePath(str3);
        fileTransferTask.setMD5(bArr);
        fileTransferTask.setFileSize(i2);
        fileTransferTask.setNodeId(str);
        fileTransferTask.setServiceId(i);
        fileTransferTask.setReceiveTask(false);
        fileTransferTask.setFileAndroidUri(uri);
        return fileTransferTask;
    }

    public static String generateTaskId(String str, int i) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str) || i == -1) {
            return ERROR_TASK_ID;
        }
        String str2 = str + "#" + i;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(str2.getBytes(Charset.forName("utf-8")));
            return im8.a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            r6p.b(TAG, "generateTaskId: can not get MD5 MessageDigest");
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public Map<String, Object> getExtra() {
        return this.mExtra;
    }

    public Uri getFileAndroidUri() {
        return this.mFileAndroidUri;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    public int getFileTransferSize() {
        return this.fileTransferSize;
    }

    public String getFinalSavePath() {
        return this.finalSavePath;
    }

    public byte[] getMD5() {
        return this.md5;
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public int getProgress() {
        return this.progress;
    }

    public int getServiceId() {
        return this.serviceId;
    }

    public synchronized State getState() {
        return this.state;
    }

    public String getTargetPath() {
        return this.targetPath;
    }

    public String getTaskId() {
        if (this.mTaskId == null) {
            this.mTaskId = generateTaskId(this.nodeId, this.transferId);
        }
        return this.mTaskId;
    }

    public String getTempFilePath() {
        if (!TextUtils.isEmpty(this.finalSavePath)) {
            return v6p.c(getTaskId(), this.finalSavePath);
        }
        r6p.b(TAG, "getTempFilePath: error finalSavePath is empty");
        return "";
    }

    public int getTransferId() {
        return this.transferId;
    }

    public String getUri() {
        return this.uri;
    }

    public boolean isAutoTransferWhenConnected() {
        return this.autoTransferWhenConnected;
    }

    public boolean isChecked() {
        return this.mChecked;
    }

    public boolean isHighPriority() {
        return false;
    }

    public boolean isReceiveTask() {
        return this.isReceiveTask;
    }

    public void readFromParcel(Parcel parcel) {
        this.uri = parcel.readString();
        this.filePath = parcel.readString();
        this.fileName = parcel.readString();
        this.targetPath = parcel.readString();
        this.nodeId = parcel.readString();
        this.autoTransferWhenConnected = parcel.readByte() != 0;
        this.md5 = parcel.createByteArray();
        this.fileSize = parcel.readInt();
        this.transferId = parcel.readInt();
        this.fileTransferSize = parcel.readInt();
        this.isReceiveTask = parcel.readByte() != 0;
        this.serviceId = parcel.readInt();
        this.errorCode = parcel.readInt();
        this.progress = parcel.readInt();
        this.mChecked = parcel.readByte() != 0;
        this.finalSavePath = parcel.readString();
        this.mTaskId = parcel.readString();
    }

    public void setAutoTransferWhenConnected(boolean z) {
        this.autoTransferWhenConnected = z;
    }

    public void setChecked(boolean z) {
        this.mChecked = z;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setFileAndroidUri(Uri uri) {
        this.mFileAndroidUri = uri;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public void setFileSize(int i) {
        this.fileSize = i;
    }

    public void setFileTransferSize(int i) {
        this.fileTransferSize = i;
    }

    public void setFinalSavePath(String str) {
        this.finalSavePath = str;
    }

    public void setMD5(byte[] bArr) {
        this.md5 = bArr;
    }

    public void setNodeId(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(this.nodeId)) {
            this.nodeId = str;
            return;
        }
        r6p.a(TAG, "setNodeId: nodeId can not set to " + str);
    }

    public void setProgress(int i) {
        this.progress = i;
    }

    public void setReceiveTask(boolean z) {
        this.isReceiveTask = z;
    }

    public void setServiceId(int i) {
        this.serviceId = i;
    }

    public synchronized void setState(State state) {
        this.state = state;
    }

    public void setTargetPath(String str) {
        this.targetPath = str;
    }

    public void setTaskId(String str) {
        this.mTaskId = str;
    }

    public void setTransferId(int i) {
        this.transferId = i;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public yn7 toFileTaskInfo() {
        yn7 yn7Var = new yn7();
        yn7Var.r(getTaskId());
        yn7Var.l(getFileName());
        yn7Var.m(getFileSize());
        yn7Var.p(isReceiveTask());
        yn7Var.q(getServiceId());
        yn7Var.s(getUri());
        yn7Var.n(getFileTransferSize());
        yn7Var.k(getErrorCode());
        yn7Var.o(getProgress());
        return yn7Var;
    }

    public String toString() {
        return "FileTransferTask{uri='" + this.uri + "', filePath='" + this.filePath + "', fileName='" + this.fileName + "', targetPath='" + this.targetPath + "', nodeId='" + d7b.a(this.nodeId) + "', autoTransferWhenConnected=" + this.autoTransferWhenConnected + ", md5=" + im8.a(this.md5) + ", fileSize=" + this.fileSize + ", transferId=" + this.transferId + ", fileTransferSize=" + this.fileTransferSize + ", serviceId=" + this.serviceId + ", isReceiveTask=" + this.isReceiveTask + ", state=" + this.state + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeString(this.filePath);
        parcel.writeString(this.fileName);
        parcel.writeString(this.targetPath);
        parcel.writeString(this.nodeId);
        parcel.writeByte(this.autoTransferWhenConnected ? (byte) 1 : (byte) 0);
        parcel.writeByteArray(this.md5);
        parcel.writeInt(this.fileSize);
        parcel.writeInt(this.transferId);
        parcel.writeInt(this.fileTransferSize);
        parcel.writeByte(this.isReceiveTask ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.serviceId);
        parcel.writeInt(this.errorCode);
        parcel.writeInt(this.progress);
        parcel.writeByte(this.mChecked ? (byte) 1 : (byte) 0);
        parcel.writeString(this.finalSavePath);
        parcel.writeString(this.mTaskId);
    }

    public FileTransferTask(Parcel parcel) {
        readFromParcel(parcel);
    }
}
