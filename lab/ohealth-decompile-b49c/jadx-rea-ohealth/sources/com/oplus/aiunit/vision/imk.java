package com.oplus.aiunit.vision;

import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.protocol.bean.SportRecordData;
import com.heytap.health.device.sportrecord.bean.SportRecordV2;
import com.heytap.health.protocol.fitness.FitnessProto$FileNameData;
import com.heytap.health.protocol.fitness.FitnessProto$TimeRangeRequest;
import com.oplus.aiunit.vision.gy4;
import com.oplus.aiunit.vision.jjc;
import com.oplus.aiunit.vision.lkk;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class imk extends oen implements lkk.b {
    public volatile boolean n = false;
    public ByteString o = null;

    public final void E() {
        FitnessProto$TimeRangeRequest fitnessProto$TimeRangeRequestX = x(5);
        int i = y9k.a(this.e).m2() ? 2 : 1;
        if (G()) {
            fitnessProto$TimeRangeRequestX = FitnessProto$TimeRangeRequest.newBuilder().setStartTimestamp(fitnessProto$TimeRangeRequestX.getStartTimestamp()).setEndTimestamp(fitnessProto$TimeRangeRequestX.getEndTimestamp()).setSupportTlv(i).build();
        }
        f2b.o("Data-Sync", "Fetch sport record time range:" + yfn.a(this.l * 1000) + "~" + yfn.a(this.m * 1000));
        this.c.M(new MessageEvent(4, 1, fitnessProto$TimeRangeRequestX.toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.fmk
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                this.i.I(aVar);
            }
        });
    }

    public final int F(ByteString byteString, int i, int i2) {
        if (y9k.a(this.e).u3()) {
            return lkk.w;
        }
        if (byteString == null || byteString.isEmpty() || byteString.size() != i) {
            return lkk.v;
        }
        int iByteAt = byteString.byteAt(i2) & 255;
        return iByteAt == 0 ? lkk.v : iByteAt == 1 ? lkk.x : iByteAt == 3 ? lkk.z : lkk.y;
    }

    public final boolean G() {
        return y9k.a(this.e).v1();
    }

    public final /* synthetic */ void I(final jjc.a aVar) {
        gy4.k.execute(new Runnable() { // from class: com.oplus.aiunit.vision.gmk
            @Override // java.lang.Runnable
            public final void run() {
                this.i.H(aVar);
            }
        });
    }

    public final /* synthetic */ void J(gy4 gy4Var, int i) {
        q(i);
    }

    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void H(jjc.a aVar) {
        if (!aVar.e()) {
            q(aVar.f() ? 5 : 2);
            return;
        }
        FitnessProto$FileNameData fitnessProto$FileNameDataL = L(aVar.d().getData());
        if (fitnessProto$FileNameDataL != null) {
            this.n = fitnessProto$FileNameDataL.getMoreData() == 1;
            this.o = fitnessProto$FileNameDataL.getFileType();
        }
        if (fitnessProto$FileNameDataL == null || fitnessProto$FileNameDataL.getFileNameList() == null || fitnessProto$FileNameDataL.getFileNameCount() <= 0) {
            f2b.o("Data-Sync", "Sport record list is empty");
            q(1);
            return;
        }
        f2b.o("Data-Sync", "Sport record list size=" + fitnessProto$FileNameDataL.getFileNameCount() + ", moreData=" + this.n + ", list=" + fitnessProto$FileNameDataL.getFileNameList().toString());
        List<String> fileNameList = fitnessProto$FileNameDataL.getFileNameList();
        f2i f2iVar = new f2i();
        for (int i = 0; i < fileNameList.size(); i++) {
            f2iVar.y(new lkk(fileNameList.get(i), F(this.o, fileNameList.size(), i), this));
        }
        f2iVar.B(true);
        f2iVar.s(new gy4.a() { // from class: com.oplus.aiunit.vision.hmk
            @Override // com.oplus.aiunit.vision.gy4.a
            public final void a(gy4 gy4Var, int i2) {
                this.a.J(gy4Var, i2);
            }
        });
        f2iVar.w();
    }

    public final FitnessProto$FileNameData L(byte[] bArr) {
        try {
            return FitnessProto$FileNameData.parseFrom(bArr);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("Data-Sync", "parseFileIndex: ex " + e);
            return null;
        }
    }

    public final void M(SportRecordData sportRecordData) {
        if (((Boolean) ur5.d(this.e).a(new Function1() { // from class: com.oplus.aiunit.vision.emk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).R7());
            }
        })).booleanValue()) {
            int i = sportRecordData.sportType;
        }
    }

    @Override // com.oplus.aiunit.vision.lkk.b
    public void b(String str, SportRecordData sportRecordData, SportRecordV2 sportRecordV2) {
        int sportType;
        long startTime;
        long endTime;
        if (sportRecordData != null) {
            sportType = sportRecordData.sportType;
            startTime = sportRecordData.startTime;
            endTime = sportRecordData.endTime;
        } else {
            sportType = sportRecordV2.getSportType();
            startTime = sportRecordV2.getStartTime();
            endTime = sportRecordV2.getEndTime();
        }
        if (sportRecordData != null && sportType == 9) {
            f2b.o("Data-Sync", "Drop band1 fitness dirty data, dataStartTime=" + startTime);
            return;
        }
        if (sportRecordData != null ? mz4.p(sportRecordData, str) : pz4.b(sportRecordV2, str)) {
            t(true);
            int i = (int) endTime;
            r(5, i);
            M(sportRecordData);
            v((int) startTime);
            u(i);
        }
    }

    @Override // com.oplus.aiunit.vision.gy4
    public void q(int i) {
        if (i != 1 || !this.n) {
            super.q(i);
            return;
        }
        f2b.o("Data-Sync", "Has more sport records, start sync again");
        this.l = -1;
        this.n = false;
        E();
    }

    @Override // com.oplus.aiunit.vision.gy4
    public synchronized void w() {
        try {
            if (this.d) {
                return;
            }
            this.d = true;
            if (k()) {
                E();
            } else {
                q(2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
