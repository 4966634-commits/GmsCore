package com.heytap.databaseengineservice.db.table.healtharchives;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.heytap.databaseengine.model.SportHealthData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\bw\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u009f\u00012\u00020\u00012\u00020\u0002:\u0002\u009f\u0001Bù\u0002\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001d\u001a\u00020\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001f\u001a\u00020 \u0012\b\b\u0002\u0010!\u001a\u00020\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010$\u001a\u00020\t\u0012\b\b\u0002\u0010%\u001a\u00020\t\u0012\b\b\u0002\u0010&\u001a\u00020\t\u0012\b\b\u0002\u0010'\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\b\u0010q\u001a\u00020\u0006H\u0016J\b\u0010r\u001a\u00020\u0006H\u0016J\t\u0010s\u001a\u00020\u0004HÆ\u0003J\t\u0010t\u001a\u00020\u0006HÂ\u0003J\t\u0010u\u001a\u00020\u0006HÆ\u0003J\t\u0010v\u001a\u00020\tHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u0086\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u0004HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020 HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0091\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020\u0004HÆ\u0003Jü\u0002\u0010\u0094\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0019\u001a\u00020\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001d\u001a\u00020\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010$\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u0010&\u001a\u00020\t2\b\b\u0002\u0010'\u001a\u00020\u0004HÆ\u0001J\u0007\u0010\u0095\u0001\u001a\u00020\tJ\u0016\u0010\u0096\u0001\u001a\u00020 2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001HÖ\u0003J\n\u0010\u0099\u0001\u001a\u00020\tHÖ\u0001J\u001b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\u0007\u0010\u009e\u0001\u001a\u00020\tR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0012\u0010\u0005\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R \u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010/\"\u0004\b9\u00101R \u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R \u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010/\"\u0004\b=\u00101R \u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010/\"\u0004\b?\u00101R \u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010/\"\u0004\bA\u00101R \u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010/\"\u0004\bC\u00101R \u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010/\"\u0004\bE\u00101R \u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010/\"\u0004\bG\u00101R \u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010/\"\u0004\bI\u00101R \u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010/\"\u0004\bK\u00101R \u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010/\"\u0004\bM\u00101R \u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010/\"\u0004\bO\u00101R \u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010/\"\u0004\bQ\u00101R \u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010/\"\u0004\bS\u00101R\u001e\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u00103\"\u0004\bU\u00105R \u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010/\"\u0004\bW\u00101R\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010+\"\u0004\bY\u0010-R \u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010/\"\u0004\b[\u00101R\u001e\u0010\u001d\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u00103\"\u0004\b]\u00105R \u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010/\"\u0004\b_\u00101R\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010`\"\u0004\ba\u0010bR\u001e\u0010!\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u00103\"\u0004\bd\u00105R \u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010/\"\u0004\bf\u00101R \u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010/\"\u0004\bh\u00101R\u001e\u0010$\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u00103\"\u0004\bj\u00105R\u001e\u0010%\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u00103\"\u0004\bl\u00105R\u001e\u0010&\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u00103\"\u0004\bn\u00105R\u001e\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010+\"\u0004\bp\u0010-¨\u0006 \u0001"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorDetail;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "dataId", "", "ssoid", "", "docId", "fileIndex", "", "bodySystem", "category", "owner", "institute", "name", "uniformName", "value", "uniformValue", DBIndicatorStat.UNIT, "uniformUnit", DBIndicatorStat.REFER, "uniformReferMan", "uniformReferWoman", DBIndicatorStat.REMIND, "uniformRemind", "valueState", "type", "dataCreatedTimestamp", "description", DBIndicatorStat.SORT, "uniformValueType", "isUniform", "", "riskRank", "explain", "dataExtends", "syncStatus", "updated", "deleted", "modifiedTimestamp", "<init>", "(JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JLjava/lang/String;ILjava/lang/String;ZILjava/lang/String;Ljava/lang/String;IIIJ)V", "getDataId", "()J", "setDataId", "(J)V", "getDocId", "()Ljava/lang/String;", "setDocId", "(Ljava/lang/String;)V", "getFileIndex", "()I", "setFileIndex", "(I)V", "getBodySystem", "setBodySystem", "getCategory", "setCategory", "getOwner", "setOwner", "getInstitute", "setInstitute", "getName", "setName", "getUniformName", "setUniformName", "getValue", "setValue", "getUniformValue", "setUniformValue", "getUnit", "setUnit", "getUniformUnit", "setUniformUnit", "getRefer", "setRefer", "getUniformReferMan", "setUniformReferMan", "getUniformReferWoman", "setUniformReferWoman", "getRemind", "setRemind", "getUniformRemind", "setUniformRemind", "getValueState", "setValueState", "getType", "setType", "getDataCreatedTimestamp", "setDataCreatedTimestamp", "getDescription", "setDescription", "getSort", "setSort", "getUniformValueType", "setUniformValueType", "()Z", "setUniform", "(Z)V", "getRiskRank", "setRiskRank", "getExplain", "setExplain", "getDataExtends", "setDataExtends", "getSyncStatus", "setSyncStatus", "getUpdated", "setUpdated", "getDeleted", "setDeleted", "getModifiedTimestamp", "setModifiedTimestamp", "getSsoid", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "copy", "describeContents", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(indices = {@Index(name = "idx_indicator_detail_ssoid_docid", value = {"ssoid", "doc_id"}), @Index(name = "idx_indicator_detail_doc_id", value = {"doc_id"})}, tableName = DBIndicatorStat.TABLE_NAME)
/* renamed from: com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class DBIndicatorStat extends SportHealthData implements Parcelable {

    @NotNull
    public static final String BODY_SYSTEM = "body_system";

    @NotNull
    public static final String CATEGORY = "category";

    @NotNull
    public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";

    @NotNull
    public static final String DATA_EXTENDS = "data_extends";

    @NotNull
    public static final String DATA_ID = "data_id";

    @NotNull
    public static final String DELETED = "deleted";

    @NotNull
    public static final String DESCRIPTION_URL = "description_url";

    @NotNull
    public static final String DOC_ID = "doc_id";

    @NotNull
    public static final String FILE_INDEX = "file_index";

    @NotNull
    public static final String INDICATOR_EXPLAIN = "explain";

    @NotNull
    public static final String INSTITUTE = "institute";

    @NotNull
    public static final String IS_UNIFORM = "is_uniform";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String NAME = "name";

    @NotNull
    public static final String OWNER = "owner";

    @NotNull
    public static final String REFER = "refer";

    @NotNull
    public static final String REMIND = "remind";

    @NotNull
    public static final String RISK_RANK = "risk_rank";

    @NotNull
    public static final String SORT = "sort";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBHealthIndicatorDetail";

    @NotNull
    public static final String TYPE = "type";

    @NotNull
    public static final String UNIFORM_NAME = "uniform_name";

    @NotNull
    public static final String UNIFORM_REFER_MAN = "uniform_refer_man";

    @NotNull
    public static final String UNIFORM_REFER_WOMAN = "uniform_refer_woman";

    @NotNull
    public static final String UNIFORM_REMIND = "uniform_remind";

    @NotNull
    public static final String UNIFORM_UNIT = "uniform_unit";

    @NotNull
    public static final String UNIFORM_VALUE = "uniform_value";

    @NotNull
    public static final String UNIFORM_VALUE_TYPE = "uniform_value_type";

    @NotNull
    public static final String UNIT = "unit";

    @NotNull
    public static final String UPDATED = "updated";

    @NotNull
    public static final String VALUE = "value";

    @NotNull
    public static final String VALUE_STATE = "value_state";

    @ColumnInfo(name = "body_system")
    @Nullable
    private String bodySystem;

    @ColumnInfo(name = "category")
    @Nullable
    private String category;

    @ColumnInfo(name = "data_created_timestamp")
    private long dataCreatedTimestamp;

    @ColumnInfo(name = "data_extends")
    @Nullable
    private String dataExtends;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "data_id")
    private long dataId;

    @ColumnInfo(name = "deleted")
    private int deleted;

    @ColumnInfo(name = DESCRIPTION_URL)
    @Nullable
    private String description;

    @ColumnInfo(name = "doc_id")
    @NotNull
    private String docId;

    @ColumnInfo(name = "explain")
    @Nullable
    private String explain;

    @ColumnInfo(name = "file_index")
    private int fileIndex;

    @ColumnInfo(name = "institute")
    @Nullable
    private String institute;

    @ColumnInfo(name = IS_UNIFORM)
    private boolean isUniform;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "name")
    @Nullable
    private String name;

    @ColumnInfo(name = "owner")
    @Nullable
    private String owner;

    @ColumnInfo(name = REFER)
    @Nullable
    private String refer;

    @ColumnInfo(name = REMIND)
    @Nullable
    private String remind;

    @ColumnInfo(name = "risk_rank")
    private int riskRank;

    @ColumnInfo(name = SORT)
    private int sort;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "type")
    @Nullable
    private String type;

    @ColumnInfo(name = UNIFORM_NAME)
    @Nullable
    private String uniformName;

    @ColumnInfo(name = UNIFORM_REFER_MAN)
    @Nullable
    private String uniformReferMan;

    @ColumnInfo(name = UNIFORM_REFER_WOMAN)
    @Nullable
    private String uniformReferWoman;

    @ColumnInfo(name = UNIFORM_REMIND)
    @Nullable
    private String uniformRemind;

    @ColumnInfo(name = UNIFORM_UNIT)
    @Nullable
    private String uniformUnit;

    @ColumnInfo(name = UNIFORM_VALUE)
    @Nullable
    private String uniformValue;

    @ColumnInfo(name = "uniform_value_type")
    @Nullable
    private String uniformValueType;

    @ColumnInfo(name = UNIT)
    @Nullable
    private String unit;

    @ColumnInfo(name = "updated")
    private int updated;

    @ColumnInfo(name = "value")
    @Nullable
    private String value;

    @ColumnInfo(name = VALUE_STATE)
    private int valueState;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBIndicatorStat> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b%\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010'\u001a\u00020\u0005H\u0007J\b\u0010(\u001a\u00020\u0005H\u0007J\b\u0010)\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorDetail$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "FILE_INDEX", "DATA_ID", "DOC_ID", "BODY_SYSTEM", "CATEGORY", "OWNER", "INSTITUTE", "NAME", "UNIFORM_NAME", "VALUE", "UNIFORM_VALUE", "UNIT", "UNIFORM_UNIT", "REFER", "UNIFORM_REFER_MAN", "UNIFORM_REFER_WOMAN", "REMIND", "UNIFORM_REMIND", "VALUE_STATE", "TYPE", "DATA_CREATED_TIMESTAMP", "DESCRIPTION_URL", "UNIFORM_VALUE_TYPE", "SORT", "IS_UNIFORM", "RISK_RANK", "INDICATOR_EXPLAIN", "DATA_EXTENDS", "DELETED", "UPDATED", "SYNC_STATUS", "MODIFIED_TIMESTAMP", "createTable", "createIndexSsoidDocId", "createIndexDocId", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail$Companion, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createIndexDocId() {
            return "CREATE INDEX IF NOT EXISTS idx_indicator_detail_doc_id ON DBHealthIndicatorDetail(doc_id)";
        }

        @JvmStatic
        @NotNull
        public final String createIndexSsoidDocId() {
            return "CREATE INDEX IF NOT EXISTS idx_indicator_detail_ssoid_docid ON DBHealthIndicatorDetail(ssoid, doc_id)";
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBHealthIndicatorDetail(data_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,ssoid TEXT not null,doc_id TEXT not null,file_index INTEGER not null,body_system TEXT,category TEXT,owner TEXT,institute TEXT,name TEXT,uniform_name TEXT,value TEXT,uniform_value TEXT,unit TEXT,uniform_unit TEXT,refer TEXT,uniform_refer_man TEXT,uniform_refer_woman TEXT,remind TEXT,uniform_remind TEXT,value_state INTEGER NOT NULL,type TEXT,data_created_timestamp INTEGER NOT NULL,description_url TEXT,uniform_value_type TEXT,sort INTEGER NOT NULL,is_uniform INTEGER NOT NULL,risk_rank INTEGER NOT NULL,data_extends TEXT,sync_status INTEGER NOT NULL,updated INTEGER NOT NULL,deleted INTEGER NOT NULL,modified_timestamp INTEGER not null)";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail$Creator */
    public static final class Creator implements Parcelable.Creator<DBIndicatorStat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBIndicatorStat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBIndicatorStat(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBIndicatorStat[] newArray(int i) {
            return new DBIndicatorStat[i];
        }
    }

    public DBIndicatorStat() {
        this(0L, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, 0L, null, 0, null, false, 0, null, null, 0, 0, 0, 0L, -1, 1, null);
    }

    /* renamed from: component2, reason: from getter */
    private final String getSsoid() {
        return this.ssoid;
    }

    public static /* synthetic */ DBIndicatorStat copy$default(DBIndicatorStat dBIndicatorStat, long j, String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i2, String str18, long j2, String str19, int i3, String str20, boolean z, int i4, String str21, String str22, int i5, int i6, int i7, long j3, int i8, int i9, Object obj) {
        long j4;
        int i10;
        int i11;
        String str23;
        String str24;
        String str25;
        String str26;
        int i12;
        String str27;
        long j5;
        String str28;
        String str29;
        boolean z2;
        int i13;
        String str30;
        String str31;
        int i14;
        int i15;
        DBIndicatorStat dBIndicatorStat2;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        String str40;
        String str41;
        String str42;
        String str43;
        long j6;
        String str44;
        int i16;
        long j7 = (i8 & 1) != 0 ? dBIndicatorStat.dataId : j;
        String str45 = (i8 & 2) != 0 ? dBIndicatorStat.ssoid : str;
        String str46 = (i8 & 4) != 0 ? dBIndicatorStat.docId : str2;
        int i17 = (i8 & 8) != 0 ? dBIndicatorStat.fileIndex : i;
        String str47 = (i8 & 16) != 0 ? dBIndicatorStat.bodySystem : str3;
        String str48 = (i8 & 32) != 0 ? dBIndicatorStat.category : str4;
        String str49 = (i8 & 64) != 0 ? dBIndicatorStat.owner : str5;
        String str50 = (i8 & 128) != 0 ? dBIndicatorStat.institute : str6;
        String str51 = (i8 & 256) != 0 ? dBIndicatorStat.name : str7;
        String str52 = (i8 & 512) != 0 ? dBIndicatorStat.uniformName : str8;
        String str53 = (i8 & 1024) != 0 ? dBIndicatorStat.value : str9;
        String str54 = (i8 & 2048) != 0 ? dBIndicatorStat.uniformValue : str10;
        String str55 = (i8 & 4096) != 0 ? dBIndicatorStat.unit : str11;
        long j8 = j7;
        String str56 = (i8 & 8192) != 0 ? dBIndicatorStat.uniformUnit : str12;
        String str57 = (i8 & 16384) != 0 ? dBIndicatorStat.refer : str13;
        String str58 = (i8 & 32768) != 0 ? dBIndicatorStat.uniformReferMan : str14;
        String str59 = (i8 & 65536) != 0 ? dBIndicatorStat.uniformReferWoman : str15;
        String str60 = (i8 & 131072) != 0 ? dBIndicatorStat.remind : str16;
        String str61 = (i8 & 262144) != 0 ? dBIndicatorStat.uniformRemind : str17;
        int i18 = (i8 & 524288) != 0 ? dBIndicatorStat.valueState : i2;
        String str62 = (i8 & 1048576) != 0 ? dBIndicatorStat.type : str18;
        String str63 = str56;
        long j9 = (i8 & 2097152) != 0 ? dBIndicatorStat.dataCreatedTimestamp : j2;
        String str64 = (i8 & 4194304) != 0 ? dBIndicatorStat.description : str19;
        int i19 = (i8 & 8388608) != 0 ? dBIndicatorStat.sort : i3;
        String str65 = str64;
        String str66 = (i8 & 16777216) != 0 ? dBIndicatorStat.uniformValueType : str20;
        boolean z3 = (i8 & 33554432) != 0 ? dBIndicatorStat.isUniform : z;
        int i20 = (i8 & 67108864) != 0 ? dBIndicatorStat.riskRank : i4;
        String str67 = (i8 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? dBIndicatorStat.explain : str21;
        String str68 = (i8 & 268435456) != 0 ? dBIndicatorStat.dataExtends : str22;
        int i21 = (i8 & 536870912) != 0 ? dBIndicatorStat.syncStatus : i5;
        int i22 = (i8 & 1073741824) != 0 ? dBIndicatorStat.updated : i6;
        int i23 = (i8 & Integer.MIN_VALUE) != 0 ? dBIndicatorStat.deleted : i7;
        if ((i9 & 1) != 0) {
            i11 = i19;
            i10 = i23;
            j4 = dBIndicatorStat.modifiedTimestamp;
            str25 = str60;
            str26 = str61;
            i12 = i18;
            str27 = str62;
            j5 = j9;
            str28 = str65;
            str29 = str66;
            z2 = z3;
            i13 = i20;
            str30 = str67;
            str31 = str68;
            i14 = i21;
            i15 = i22;
            str32 = str57;
            str33 = str45;
            str34 = str46;
            str35 = str47;
            str36 = str48;
            str37 = str49;
            str38 = str50;
            str39 = str51;
            str40 = str52;
            str41 = str53;
            str42 = str54;
            str43 = str55;
            str23 = str58;
            str24 = str59;
            str44 = str63;
            dBIndicatorStat2 = dBIndicatorStat;
            i16 = i17;
            j6 = j8;
        } else {
            j4 = j3;
            i10 = i23;
            i11 = i19;
            str23 = str58;
            str24 = str59;
            str25 = str60;
            str26 = str61;
            i12 = i18;
            str27 = str62;
            j5 = j9;
            str28 = str65;
            str29 = str66;
            z2 = z3;
            i13 = i20;
            str30 = str67;
            str31 = str68;
            i14 = i21;
            i15 = i22;
            dBIndicatorStat2 = dBIndicatorStat;
            str32 = str57;
            str33 = str45;
            str34 = str46;
            str35 = str47;
            str36 = str48;
            str37 = str49;
            str38 = str50;
            str39 = str51;
            str40 = str52;
            str41 = str53;
            str42 = str54;
            str43 = str55;
            j6 = j8;
            str44 = str63;
            i16 = i17;
        }
        return dBIndicatorStat2.copy(j6, str33, str34, i16, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str32, str23, str24, str25, str26, i12, str27, j5, str28, i11, str29, z2, i13, str30, str31, i14, i15, i10, j4);
    }

    @JvmStatic
    @NotNull
    public static final String createIndexDocId() {
        return INSTANCE.createIndexDocId();
    }

    @JvmStatic
    @NotNull
    public static final String createIndexSsoidDocId() {
        return INSTANCE.createIndexSsoidDocId();
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    /* renamed from: component1, reason: from getter */
    public final long getDataId() {
        return this.dataId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getUniformName() {
        return this.uniformName;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getUniformValue() {
        return this.uniformValue;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getUniformUnit() {
        return this.uniformUnit;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getRefer() {
        return this.refer;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getUniformReferMan() {
        return this.uniformReferMan;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getUniformReferWoman() {
        return this.uniformReferWoman;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getRemind() {
        return this.remind;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getUniformRemind() {
        return this.uniformRemind;
    }

    /* renamed from: component20, reason: from getter */
    public final int getValueState() {
        return this.valueState;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component22, reason: from getter */
    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component24, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final String getUniformValueType() {
        return this.uniformValueType;
    }

    /* renamed from: component26, reason: from getter */
    public final boolean getIsUniform() {
        return this.isUniform;
    }

    /* renamed from: component27, reason: from getter */
    public final int getRiskRank() {
        return this.riskRank;
    }

    @Nullable
    /* renamed from: component28, reason: from getter */
    public final String getExplain() {
        return this.explain;
    }

    @Nullable
    /* renamed from: component29, reason: from getter */
    public final String getDataExtends() {
        return this.dataExtends;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* renamed from: component30, reason: from getter */
    public final int getSyncStatus() {
        return this.syncStatus;
    }

    /* renamed from: component31, reason: from getter */
    public final int getUpdated() {
        return this.updated;
    }

    /* renamed from: component32, reason: from getter */
    public final int getDeleted() {
        return this.deleted;
    }

    /* renamed from: component33, reason: from getter */
    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    /* renamed from: component4, reason: from getter */
    public final int getFileIndex() {
        return this.fileIndex;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getBodySystem() {
        return this.bodySystem;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getInstitute() {
        return this.institute;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final DBIndicatorStat copy(@NonNull long dataId, @NonNull @NotNull String ssoid, @NonNull @NotNull String docId, int fileIndex, @Nullable String bodySystem, @Nullable String category, @Nullable String owner, @Nullable String institute, @Nullable String name, @Nullable String uniformName, @Nullable String value, @Nullable String uniformValue, @Nullable String unit, @Nullable String uniformUnit, @Nullable String refer, @Nullable String uniformReferMan, @Nullable String uniformReferWoman, @Nullable String remind, @Nullable String uniformRemind, int valueState, @Nullable String type, long dataCreatedTimestamp, @Nullable String description, int sort, @Nullable String uniformValueType, boolean isUniform, int riskRank, @Nullable String explain, @Nullable String dataExtends, int syncStatus, int updated, int deleted, long modifiedTimestamp) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(docId, "docId");
        return new DBIndicatorStat(dataId, ssoid, docId, fileIndex, bodySystem, category, owner, institute, name, uniformName, value, uniformValue, unit, uniformUnit, refer, uniformReferMan, uniformReferWoman, remind, uniformRemind, valueState, type, dataCreatedTimestamp, description, sort, uniformValueType, isUniform, riskRank, explain, dataExtends, syncStatus, updated, deleted, modifiedTimestamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBIndicatorStat)) {
            return false;
        }
        DBIndicatorStat dBIndicatorStat = (DBIndicatorStat) other;
        return this.dataId == dBIndicatorStat.dataId && Intrinsics.areEqual(this.ssoid, dBIndicatorStat.ssoid) && Intrinsics.areEqual(this.docId, dBIndicatorStat.docId) && this.fileIndex == dBIndicatorStat.fileIndex && Intrinsics.areEqual(this.bodySystem, dBIndicatorStat.bodySystem) && Intrinsics.areEqual(this.category, dBIndicatorStat.category) && Intrinsics.areEqual(this.owner, dBIndicatorStat.owner) && Intrinsics.areEqual(this.institute, dBIndicatorStat.institute) && Intrinsics.areEqual(this.name, dBIndicatorStat.name) && Intrinsics.areEqual(this.uniformName, dBIndicatorStat.uniformName) && Intrinsics.areEqual(this.value, dBIndicatorStat.value) && Intrinsics.areEqual(this.uniformValue, dBIndicatorStat.uniformValue) && Intrinsics.areEqual(this.unit, dBIndicatorStat.unit) && Intrinsics.areEqual(this.uniformUnit, dBIndicatorStat.uniformUnit) && Intrinsics.areEqual(this.refer, dBIndicatorStat.refer) && Intrinsics.areEqual(this.uniformReferMan, dBIndicatorStat.uniformReferMan) && Intrinsics.areEqual(this.uniformReferWoman, dBIndicatorStat.uniformReferWoman) && Intrinsics.areEqual(this.remind, dBIndicatorStat.remind) && Intrinsics.areEqual(this.uniformRemind, dBIndicatorStat.uniformRemind) && this.valueState == dBIndicatorStat.valueState && Intrinsics.areEqual(this.type, dBIndicatorStat.type) && this.dataCreatedTimestamp == dBIndicatorStat.dataCreatedTimestamp && Intrinsics.areEqual(this.description, dBIndicatorStat.description) && this.sort == dBIndicatorStat.sort && Intrinsics.areEqual(this.uniformValueType, dBIndicatorStat.uniformValueType) && this.isUniform == dBIndicatorStat.isUniform && this.riskRank == dBIndicatorStat.riskRank && Intrinsics.areEqual(this.explain, dBIndicatorStat.explain) && Intrinsics.areEqual(this.dataExtends, dBIndicatorStat.dataExtends) && this.syncStatus == dBIndicatorStat.syncStatus && this.updated == dBIndicatorStat.updated && this.deleted == dBIndicatorStat.deleted && this.modifiedTimestamp == dBIndicatorStat.modifiedTimestamp;
    }

    @Nullable
    public final String getBodySystem() {
        return this.bodySystem;
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    @Nullable
    public final String getDataExtends() {
        return this.dataExtends;
    }

    public final long getDataId() {
        return this.dataId;
    }

    public final int getDeleted() {
        return this.deleted;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getDocId() {
        return this.docId;
    }

    @Nullable
    public final String getExplain() {
        return this.explain;
    }

    public final int getFileIndex() {
        return this.fileIndex;
    }

    @Nullable
    public final String getInstitute() {
        return this.institute;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    public final String getRefer() {
        return this.refer;
    }

    @Nullable
    public final String getRemind() {
        return this.remind;
    }

    public final int getRiskRank() {
        return this.riskRank;
    }

    public final int getSort() {
        return this.sort;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getUniformName() {
        return this.uniformName;
    }

    @Nullable
    public final String getUniformReferMan() {
        return this.uniformReferMan;
    }

    @Nullable
    public final String getUniformReferWoman() {
        return this.uniformReferWoman;
    }

    @Nullable
    public final String getUniformRemind() {
        return this.uniformRemind;
    }

    @Nullable
    public final String getUniformUnit() {
        return this.uniformUnit;
    }

    @Nullable
    public final String getUniformValue() {
        return this.uniformValue;
    }

    @Nullable
    public final String getUniformValueType() {
        return this.uniformValueType;
    }

    @Nullable
    public final String getUnit() {
        return this.unit;
    }

    public final int getUpdated() {
        return this.updated;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public final int getValueState() {
        return this.valueState;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.dataId) * 31) + this.ssoid.hashCode()) * 31) + this.docId.hashCode()) * 31) + Integer.hashCode(this.fileIndex)) * 31;
        String str = this.bodySystem;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.category;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.owner;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.institute;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uniformName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.value;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.uniformValue;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.unit;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.uniformUnit;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.refer;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.uniformReferMan;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.uniformReferWoman;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.remind;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.uniformRemind;
        int iHashCode16 = (((iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31) + Integer.hashCode(this.valueState)) * 31;
        String str16 = this.type;
        int iHashCode17 = (((iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31) + Long.hashCode(this.dataCreatedTimestamp)) * 31;
        String str17 = this.description;
        int iHashCode18 = (((iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31) + Integer.hashCode(this.sort)) * 31;
        String str18 = this.uniformValueType;
        int iHashCode19 = (((((iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31) + Boolean.hashCode(this.isUniform)) * 31) + Integer.hashCode(this.riskRank)) * 31;
        String str19 = this.explain;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.dataExtends;
        return ((((((((iHashCode20 + (str20 != null ? str20.hashCode() : 0)) * 31) + Integer.hashCode(this.syncStatus)) * 31) + Integer.hashCode(this.updated)) * 31) + Integer.hashCode(this.deleted)) * 31) + Long.hashCode(this.modifiedTimestamp);
    }

    public final boolean isUniform() {
        return this.isUniform;
    }

    public final void setBodySystem(@Nullable String str) {
        this.bodySystem = str;
    }

    public final void setCategory(@Nullable String str) {
        this.category = str;
    }

    public final void setDataCreatedTimestamp(long j) {
        this.dataCreatedTimestamp = j;
    }

    public final void setDataExtends(@Nullable String str) {
        this.dataExtends = str;
    }

    public final void setDataId(long j) {
        this.dataId = j;
    }

    public final void setDeleted(int i) {
        this.deleted = i;
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setDocId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.docId = str;
    }

    public final void setExplain(@Nullable String str) {
        this.explain = str;
    }

    public final void setFileIndex(int i) {
        this.fileIndex = i;
    }

    public final void setInstitute(@Nullable String str) {
        this.institute = str;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setOwner(@Nullable String str) {
        this.owner = str;
    }

    public final void setRefer(@Nullable String str) {
        this.refer = str;
    }

    public final void setRemind(@Nullable String str) {
        this.remind = str;
    }

    public final void setRiskRank(int i) {
        this.riskRank = i;
    }

    public final void setSort(int i) {
        this.sort = i;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setUniform(boolean z) {
        this.isUniform = z;
    }

    public final void setUniformName(@Nullable String str) {
        this.uniformName = str;
    }

    public final void setUniformReferMan(@Nullable String str) {
        this.uniformReferMan = str;
    }

    public final void setUniformReferWoman(@Nullable String str) {
        this.uniformReferWoman = str;
    }

    public final void setUniformRemind(@Nullable String str) {
        this.uniformRemind = str;
    }

    public final void setUniformUnit(@Nullable String str) {
        this.uniformUnit = str;
    }

    public final void setUniformValue(@Nullable String str) {
        this.uniformValue = str;
    }

    public final void setUniformValueType(@Nullable String str) {
        this.uniformValueType = str;
    }

    public final void setUnit(@Nullable String str) {
        this.unit = str;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    public final void setValue(@Nullable String str) {
        this.value = str;
    }

    public final void setValueState(int i) {
        this.valueState = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBIndicatorStat(ssoid='" + this.ssoid + "', fileIndex='" + this.fileIndex + "', dataId='" + this.dataId + "', docId='" + this.docId + "', bodySystem='" + this.bodySystem + "', category='" + this.category + "', institute='" + this.institute + "', owner='" + this.owner + "', name='" + this.name + "', value='" + this.value + "', unit='" + this.unit + "', refer='" + this.refer + "', uniformName='" + this.uniformName + "', uniformValue='" + this.uniformValue + "', uniformUnit='" + this.uniformUnit + "', uniformReferMan='" + this.uniformReferMan + "', uniformReferWoman='" + this.uniformReferWoman + "', uniformRemind='" + this.uniformRemind + "', remind='" + this.remind + "', description='" + this.description + "',uniformValueType='" + this.uniformValueType + "' valueState='" + this.valueState + "', type='" + this.type + "', dataCreatedTimestamp='" + this.dataCreatedTimestamp + "', sort='" + this.sort + "', isUniform='" + this.isUniform + "' , riskRank='" + this.riskRank + "' explain='" + this.explain + "'  dataExtends=‘" + this.dataExtends + "’, syncStatus='" + this.syncStatus + "', updated='" + this.updated + "' , deleted='" + this.deleted + "' modifiedTimestamp='" + this.modifiedTimestamp + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.dataId);
        dest.writeString(this.ssoid);
        dest.writeString(this.docId);
        dest.writeInt(this.fileIndex);
        dest.writeString(this.bodySystem);
        dest.writeString(this.category);
        dest.writeString(this.owner);
        dest.writeString(this.institute);
        dest.writeString(this.name);
        dest.writeString(this.uniformName);
        dest.writeString(this.value);
        dest.writeString(this.uniformValue);
        dest.writeString(this.unit);
        dest.writeString(this.uniformUnit);
        dest.writeString(this.refer);
        dest.writeString(this.uniformReferMan);
        dest.writeString(this.uniformReferWoman);
        dest.writeString(this.remind);
        dest.writeString(this.uniformRemind);
        dest.writeInt(this.valueState);
        dest.writeString(this.type);
        dest.writeLong(this.dataCreatedTimestamp);
        dest.writeString(this.description);
        dest.writeInt(this.sort);
        dest.writeString(this.uniformValueType);
        dest.writeInt(this.isUniform ? 1 : 0);
        dest.writeInt(this.riskRank);
        dest.writeString(this.explain);
        dest.writeString(this.dataExtends);
        dest.writeInt(this.syncStatus);
        dest.writeInt(this.updated);
        dest.writeInt(this.deleted);
        dest.writeLong(this.modifiedTimestamp);
    }

    public /* synthetic */ DBIndicatorStat(long j, String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i2, String str18, long j2, String str19, int i3, String str20, boolean z, int i4, String str21, String str22, int i5, int i6, int i7, long j3, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0L : j, (i8 & 2) != 0 ? "" : str, (i8 & 4) == 0 ? str2 : "", (i8 & 8) != 0 ? 0 : i, (i8 & 16) != 0 ? null : str3, (i8 & 32) != 0 ? null : str4, (i8 & 64) != 0 ? null : str5, (i8 & 128) != 0 ? null : str6, (i8 & 256) != 0 ? null : str7, (i8 & 512) != 0 ? null : str8, (i8 & 1024) != 0 ? null : str9, (i8 & 2048) != 0 ? null : str10, (i8 & 4096) != 0 ? null : str11, (i8 & 8192) != 0 ? null : str12, (i8 & 16384) != 0 ? null : str13, (i8 & 32768) != 0 ? null : str14, (i8 & 65536) != 0 ? null : str15, (i8 & 131072) != 0 ? null : str16, (i8 & 262144) != 0 ? null : str17, (i8 & 524288) != 0 ? 0 : i2, (i8 & 1048576) != 0 ? null : str18, (i8 & 2097152) != 0 ? 0L : j2, (i8 & 4194304) != 0 ? null : str19, (i8 & 8388608) != 0 ? 0 : i3, (i8 & 16777216) != 0 ? null : str20, (i8 & 33554432) != 0 ? false : z, (i8 & 67108864) != 0 ? 0 : i4, (i8 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : str21, (i8 & 268435456) != 0 ? null : str22, (i8 & 536870912) != 0 ? 0 : i5, (i8 & 1073741824) != 0 ? 0 : i6, (i8 & Integer.MIN_VALUE) != 0 ? 0 : i7, (i9 & 1) != 0 ? 0L : j3);
    }

    public DBIndicatorStat(@NonNull long j, @NonNull @NotNull String ssoid, @NonNull @NotNull String docId, int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, int i2, @Nullable String str16, long j2, @Nullable String str17, int i3, @Nullable String str18, boolean z, int i4, @Nullable String str19, @Nullable String str20, int i5, int i6, int i7, long j3) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(docId, "docId");
        this.dataId = j;
        this.ssoid = ssoid;
        this.docId = docId;
        this.fileIndex = i;
        this.bodySystem = str;
        this.category = str2;
        this.owner = str3;
        this.institute = str4;
        this.name = str5;
        this.uniformName = str6;
        this.value = str7;
        this.uniformValue = str8;
        this.unit = str9;
        this.uniformUnit = str10;
        this.refer = str11;
        this.uniformReferMan = str12;
        this.uniformReferWoman = str13;
        this.remind = str14;
        this.uniformRemind = str15;
        this.valueState = i2;
        this.type = str16;
        this.dataCreatedTimestamp = j2;
        this.description = str17;
        this.sort = i3;
        this.uniformValueType = str18;
        this.isUniform = z;
        this.riskRank = i4;
        this.explain = str19;
        this.dataExtends = str20;
        this.syncStatus = i5;
        this.updated = i6;
        this.deleted = i7;
        this.modifiedTimestamp = j3;
    }
}
