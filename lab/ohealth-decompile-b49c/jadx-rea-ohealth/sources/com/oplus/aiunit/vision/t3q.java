package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.UUID;

@SuppressLint({"InlinedApi"})
/* loaded from: classes7.dex */
public class t3q extends n3q {
    public boolean e;
    public int f;
    public LSUpgradeState g;
    public boolean h;
    public List i;
    public File j;
    public x4q k;
    public v5q l;
    public boolean m;
    public j5q n;
    public int p;
    public int q;
    public String r;
    public Queue s;
    public int t;
    public com.lifesense.plugin.ble.device.proto.a u;
    public v6q v;
    public jaq w;
    public boolean x;
    public int d = 10;
    public int o = 3;
    public naq y = new w4q(this);

    public t3q(jaq jaqVar, String str, File file) {
        this.p = 0;
        this.r = str;
        this.j = file;
        this.k = new x4q(file, 120, 20);
        m(j(this.r, "download file=" + this.j.getName() + "; fileSize=" + this.k.f(), com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        this.w = jaqVar;
        this.g = LSUpgradeState.Upgrading;
        this.p = 0;
        Queue queueM = M();
        this.s = queueM;
        v6q v6qVar = (v6q) queueM.remove();
        this.v = v6qVar;
        this.u = v6qVar.a();
    }

    @SuppressLint({"InlinedApi"})
    private synchronized void A(byte[] bArr, UUID uuid, int i) {
        jaq jaqVar = this.w;
        if (jaqVar != null) {
            jaqVar.E2(bArr, uuid, i);
        }
    }

    private void F(int i) {
        int i2 = this.t;
        if (i2 == i || i2 >= i) {
            return;
        }
        this.t = i;
        this.w.a3(i);
    }

    @SuppressLint({"InlinedApi"})
    private synchronized void H(byte[] bArr, UUID uuid, int i) {
        jaq jaqVar = this.w;
        if (jaqVar != null) {
            jaqVar.j3(bArr, uuid, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i) {
        this.k.c(i);
        x4q x4qVar = this.k;
        v5q v5qVar = this.l;
        j5q j5qVarB = x4qVar.b(v5qVar.d, v5qVar.b);
        this.n = j5qVarB;
        if (j5qVarB == null || j5qVarB.c()) {
            m(j(this.r, "no file block to send,is over=" + this.u + "; mtu=" + i, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            r(L());
            return;
        }
        com.lifesense.plugin.ble.device.proto.a aVar = this.u;
        if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE) {
            r(aVar);
            return;
        }
        m(j(this.r, "failed to send file block,state error=" + this.u + "; mtu=" + i, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
    }

    private void q(LSUpgradeState lSUpgradeState, int i) {
        t3q t3qVar;
        LSUpgradeState lSUpgradeState2 = LSUpgradeState.UpgradeFailure;
        if (lSUpgradeState2 == this.g) {
            return;
        }
        if (lSUpgradeState2 == lSUpgradeState) {
            t3qVar = this;
            t3qVar.m(t3qVar.j(this.r, "failed to upgrade device,progress =" + this.t + ",offset=" + this.q, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, false));
        } else {
            t3qVar = this;
        }
        t3qVar.g = lSUpgradeState;
        t3qVar.w.l2(lSUpgradeState, i);
    }

    private void r(com.lifesense.plugin.ble.device.proto.a aVar) {
        if (aVar == null) {
            m(j(this.r, "failed to handle working flow,program exception....", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, false));
            q(LSUpgradeState.UpgradeFailure, LSErrorCode.Unknown.getCode());
        }
        switch (s5q.a[aVar.ordinal()]) {
            case 1:
                this.h = false;
                List listD = v5q.d(this.k.d());
                this.i = listD;
                A((byte[]) listD.remove(0), p9q.K, 2);
                break;
            case 2:
                m5q.b();
                this.e = false;
                H(this.n.b(), p9q.L, 1);
                break;
            case 3:
                m5q.e();
                this.m = false;
                this.e = false;
                byte[] bArrG = this.k.g(this.l.d, this.n.b);
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(20).order(ByteOrder.BIG_ENDIAN);
                byteBufferOrder.put((byte) 3);
                byteBufferOrder.put((byte) 1);
                byteBufferOrder.put((byte) 12);
                byteBufferOrder.putInt(this.n.b);
                byteBufferOrder.put(bArrG);
                byteBufferOrder.putInt(this.l.d);
                A(Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position()), p9q.K, 2);
                break;
            case 4:
                m5q.e();
                this.e = false;
                A(new byte[]{4, 1, 0}, p9q.K, 2);
                break;
            case 5:
                this.e = false;
                A(new byte[]{5, 1, 0}, p9q.K, 2);
                break;
            case 6:
                this.e = false;
                A(new byte[]{6, 1, 0}, p9q.K, 2);
                break;
            case 7:
                m5q.c(this, "waiting for data.", 2);
                break;
            default:
                m(j(this.r, "failed to handle this action,undefined." + aVar, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                break;
        }
    }

    private void x(byte[] bArr) {
        byte b = bArr[2];
        if (b != 0) {
            q(LSUpgradeState.UpgradeFailure, v5q.a(b));
            return;
        }
        this.h = true;
        v5q v5qVarB = v5q.b(bArr);
        this.l = v5qVarB;
        v5qVarB.b = Math.min(v5qVarB.b, this.d);
        v5q v5qVar = this.l;
        this.d = v5qVar.b;
        m(j(this.r, v5qVar.c(), com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
        int i = this.l.a;
        if (i <= 20 || i > 255) {
            p(20);
        } else {
            if (this.w.G2(i + 3)) {
                return;
            }
            p(20);
        }
    }

    private void y(byte[] bArr, String str, String str2) {
        t3q t3qVar;
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 3, bArr2, 0, 4);
        int iC = o3q.C(bArr2);
        this.l.d = iC;
        this.q = iC;
        byte b = bArr[2];
        if (b == 0) {
            if (this.p > 0) {
                t3qVar = this;
                t3qVar.m(t3qVar.j(this.r, str, com.lifesense.plugin.ble.b.a.a.Receive_Data, str2, true));
            } else {
                t3qVar = this;
            }
            t3qVar.p = 0;
            t3qVar.e = true;
            t3qVar.f = 0;
            x4q x4qVar = t3qVar.k;
            v5q v5qVar = t3qVar.l;
            j5q j5qVarB = x4qVar.b(v5qVar.d, v5qVar.b);
            t3qVar.n = j5qVarB;
            com.lifesense.plugin.ble.device.proto.a aVar = t3qVar.u;
            if (aVar != com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE) {
                if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND) {
                    t3qVar.r(aVar);
                    return;
                }
                return;
            } else {
                if (j5qVarB != null && !j5qVarB.c()) {
                    t3qVar.r(t3qVar.u);
                    return;
                }
                t3qVar.m(t3qVar.j(t3qVar.r, "Update Node=" + o3q.y(bArr) + "; offset=" + iC, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
                t3qVar.r(t3qVar.L());
                return;
            }
        }
        m(j(this.r, str, com.lifesense.plugin.ble.b.a.a.Receive_Data, str2, true));
        if (b != 1) {
            byte b2 = bArr[2];
            String str3 = this.r;
            com.lifesense.plugin.ble.b.a.a aVar2 = com.lifesense.plugin.ble.b.a.a.Upgrade_Message;
            if (b2 == 2) {
                m(j(str3, "failed to send file block,device flash exception....", aVar2, null, false));
                q(LSUpgradeState.UpgradeFailure, LSErrorCode.FlashSaveFailed.getCode());
                return;
            } else {
                m(j(str3, "failed to send file block,device exception....", aVar2, null, false));
                q(LSUpgradeState.UpgradeFailure, LSErrorCode.Unknown.getCode());
                return;
            }
        }
        int i = this.p;
        if (i >= this.o) {
            this.p = 0;
            q(LSUpgradeState.UpgradeFailure, LSErrorCode.ConfirmTimeout.getCode());
            return;
        }
        this.p = i + 1;
        this.e = true;
        this.f = 0;
        x4q x4qVar2 = this.k;
        v5q v5qVar2 = this.l;
        j5q j5qVarB2 = x4qVar2.b(v5qVar2.d, v5qVar2.b);
        this.n = j5qVarB2;
        if (j5qVarB2 == null) {
            m(j(this.r, "failed to send file block,exception=" + iC, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            this.p = 0;
            q(LSUpgradeState.UpgradeFailure, LSErrorCode.ConfirmTimeout.getCode());
            return;
        }
        String str4 = "resend file block with offset address:[" + Long.toHexString(iC) + "]; count=" + this.p;
        String str5 = this.r;
        com.lifesense.plugin.ble.b.a.a aVar3 = com.lifesense.plugin.ble.b.a.a.Upgrade_Message;
        m(j(str5, str4, aVar3, null, true));
        if (this.m && this.u == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE) {
            j5q j5qVar = this.n;
            if (j5qVar != null && !j5qVar.c()) {
                r(this.u);
            } else {
                m(j(this.r, "failed to resend file block,program exception....", aVar3, null, false));
                q(LSUpgradeState.UpgradeFailure, LSErrorCode.Unknown.getCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(byte[] bArr, UUID uuid) {
        j5q j5qVar;
        com.lifesense.plugin.ble.device.proto.a aVar = this.u;
        if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_FILE_HEADER) {
            byte[] bArr2 = this.i.size() > 0 ? (byte[]) this.i.remove(0) : null;
            if (bArr2 != null && bArr2.length > 0) {
                A(bArr2, p9q.K, 2);
                return;
            }
            jaq jaqVar = this.w;
            if (jaqVar != null) {
                jaqVar.J3();
            }
            com.lifesense.plugin.ble.device.proto.a aVarL = L();
            this.u = aVarL;
            if (aVarL != com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE || !this.h || (j5qVar = this.n) == null || j5qVar.c()) {
                return;
            }
            r(this.u);
            return;
        }
        com.lifesense.plugin.ble.device.proto.a aVar2 = com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE;
        if (aVar == aVar2) {
            this.f++;
            j5q j5qVar2 = this.n;
            if (j5qVar2 == null || j5qVar2.c()) {
                com.lifesense.plugin.ble.device.proto.a aVar3 = com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_BLOCK_CONFIRM_COMMAND;
                this.u = aVar3;
                r(aVar3);
                return;
            }
            int i = this.f;
            if (i <= 0 || i % this.d != 0) {
                r(this.u);
                return;
            }
            com.lifesense.plugin.ble.device.proto.a aVar4 = com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_BLOCK_CONFIRM_COMMAND;
            this.u = aVar4;
            r(aVar4);
            return;
        }
        if (aVar != com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_BLOCK_CONFIRM_COMMAND) {
            if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND) {
                com.lifesense.plugin.ble.device.proto.a aVarL2 = L();
                this.u = aVarL2;
                if (this.e && aVarL2 == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND) {
                    r(aVarL2);
                    return;
                }
                return;
            }
            if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND) {
                com.lifesense.plugin.ble.device.proto.a aVarL3 = L();
                this.u = aVarL3;
                if (this.e && aVarL3 == com.lifesense.plugin.ble.device.proto.a.WRITE_START_UPGRADING_NOTIFY_COMMAND) {
                    r(aVarL3);
                    return;
                }
                return;
            }
            return;
        }
        this.m = true;
        this.u = aVar2;
        j5q j5qVar3 = this.n;
        if (j5qVar3 != null && !j5qVar3.c()) {
            if (this.e) {
                r(this.u);
                return;
            }
            return;
        }
        if (this.e) {
            com.lifesense.plugin.ble.device.proto.a aVarL4 = L();
            this.u = aVarL4;
            if (aVarL4 == com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND) {
                r(aVarL4);
                return;
            }
            return;
        }
        if (this.f == 0) {
            this.u = aVar2;
            j5q j5qVar4 = this.n;
            if (j5qVar4 == null || j5qVar4.c()) {
                return;
            }
            r(this.u);
        }
    }

    public boolean C(UUID uuid, int i, byte[] bArr) {
        q8q q8qVarP;
        if (q3q.m || uuid == null) {
            return true;
        }
        int iC = (bArr == null || bArr.length < 1) ? 0 : o3q.c(bArr[0]);
        if (p9q.L.equals(uuid) && 1 == i) {
            return q3q.m;
        }
        if (p9q.K.equals(uuid) && 3 == iC) {
            return q3q.m;
        }
        if (!p9q.J.equals(uuid) || (q8qVarP = k3q.p(bArr, null)) == null || q8qVarP.v() == null || 3 != o3q.c(q8qVarP.v()[0])) {
            return true;
        }
        return q3q.m;
    }

    public naq J() {
        return this.y;
    }

    public synchronized com.lifesense.plugin.ble.device.proto.a L() {
        Queue queue = this.s;
        if (queue == null) {
            this.v = null;
            this.u = null;
            return null;
        }
        queue.remove(this.v);
        v6q v6qVar = (v6q) this.s.peek();
        this.v = v6qVar;
        if (v6qVar == null || v6qVar.a() == null) {
            return null;
        }
        this.u = this.v.a();
        m5q.c(this, "next step is :" + this.u, 3);
        return this.u;
    }

    public final Queue M() {
        LinkedList linkedList = new LinkedList();
        v6q v6qVar = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_FILE_HEADER, null);
        v6q v6qVar2 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DATA_TO_DEVICE, null);
        v6q v6qVar3 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_START_VERIFY_COMMAND, null);
        v6q v6qVar4 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND, null);
        v6q v6qVar5 = new v6q(com.lifesense.plugin.ble.device.proto.a.WRITE_START_UPGRADING_NOTIFY_COMMAND, null);
        v6q v6qVar6 = new v6q(com.lifesense.plugin.ble.device.proto.a.WAITING_TO_RECEIVE_DATA, null);
        linkedList.add(v6qVar);
        linkedList.add(v6qVar2);
        linkedList.add(v6qVar3);
        linkedList.add(v6qVar4);
        linkedList.add(v6qVar5);
        linkedList.add(v6qVar6);
        return linkedList;
    }

    public void b() {
        m(j(this.r, "cancel file downloading.", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.x = true;
    }

    public void o() {
        com.lifesense.plugin.ble.device.proto.a aVar = this.u;
        if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_UPGRADE_FILE_HEADER) {
            this.x = false;
            r(aVar);
            return;
        }
        m(j(this.r, "failed to start downloading,status error=" + this.u, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
    }

    public final void w(UUID uuid, UUID uuid2, byte[] bArr) {
        int iA;
        String strA = o3q.A(bArr);
        String strK = d5q.k(uuid2);
        byte[] bArrE = v5q.e(bArr);
        if (bArrE[0] == 16) {
            byte b = bArrE[1];
            if (b == 2) {
                x(bArrE);
                return;
            }
            if (b == 3) {
                if (bArrE.length >= 9) {
                    byte[] bArr2 = new byte[2];
                    System.arraycopy(bArrE, bArrE.length - 2, bArr2, 0, 2);
                    iA = o3q.e(ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN).getShort()) / 100;
                } else {
                    x4q x4qVar = this.k;
                    v5q v5qVar = this.l;
                    iA = o5q.a(100, (int) (Math.max(x4qVar.a(v5qVar.c, v5qVar.d, v5qVar.e), 0.01f) * 100.0f));
                }
                F(iA);
                y(bArrE, strA, strK);
                return;
            }
            if (b == 4) {
                if (bArrE[2] != 0) {
                    q(LSUpgradeState.UpgradeFailure, LSErrorCode.FileVerificationFailed.getCode());
                    return;
                }
                this.e = true;
                com.lifesense.plugin.ble.device.proto.a aVar = this.u;
                if (aVar == com.lifesense.plugin.ble.device.proto.a.WRITE_FILE_DOWNLOAD_COMPLETE_COMMAND) {
                    r(aVar);
                }
                F(100);
                return;
            }
            if (b == 5) {
                this.e = true;
                com.lifesense.plugin.ble.device.proto.a aVar2 = this.u;
                if (aVar2 == com.lifesense.plugin.ble.device.proto.a.WRITE_START_UPGRADING_NOTIFY_COMMAND) {
                    r(aVar2);
                    return;
                }
                return;
            }
            if (b == 6) {
                this.e = true;
                byte b2 = bArrE[2];
                if (b2 == 0) {
                    this.u = L();
                    q(LSUpgradeState.UpgradeSuccess, 0);
                } else if (b2 == 1) {
                    q(LSUpgradeState.UpgradeFailure, LSErrorCode.LowBattery.getCode());
                } else {
                    q(LSUpgradeState.UpgradeFailure, LSErrorCode.Unknown.getCode());
                }
            }
        }
    }
}
