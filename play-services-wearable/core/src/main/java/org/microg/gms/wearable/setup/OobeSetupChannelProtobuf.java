package org.microg.gms.wearable.setup;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Minimal wire encoder for wear_companion SetupChannel ({@code zzajw}) messages.
 * Matches OHealth {@code zzggv.zzad()} CONNECTION_INFO layout from jadx.
 */
public final class OobeSetupChannelProtobuf {

    /** {@link com.google.android.gms.internal.wear_companion.zzajv#CONNECTION_INFO} */
    public static final int MESSAGE_TYPE_CONNECTION_INFO = 7;

    private OobeSetupChannelProtobuf() {
    }

    /**
     * Builds CONNECTION_INFO (type 7) with nested {@code zzagw}/{@code zzagk} (MNC, MCC, operator).
     * Empty MCC/MNC/operator are valid when telephony is absent (non-null message).
     */
    public static byte[] encodeConnectionInfoMessage(int mnc, int mcc, String operatorName)
            throws IOException {
        byte[] agkBytes = encodeConnectionInfoDetails(mnc, mcc, operatorName);
        ByteArrayOutputStream agw = new ByteArrayOutputStream();
        writeTag(agw, 1, WIRETYPE_LENGTH_DELIMITED);
        writeVarint(agw, agkBytes.length);
        agw.write(agkBytes, 0, agkBytes.length);

        ByteArrayOutputStream msg = new ByteArrayOutputStream();
        writeTag(msg, 1, WIRETYPE_VARINT);
        writeVarint(msg, MESSAGE_TYPE_CONNECTION_INFO);
        byte[] agwBytes = agw.toByteArray();
        writeTag(msg, 8, WIRETYPE_LENGTH_DELIMITED);
        writeVarint(msg, agwBytes.length);
        msg.write(agwBytes, 0, agwBytes.length);
        return msg.toByteArray();
    }

    static byte[] encodeConnectionInfoDetails(int mnc, int mcc, String operatorName)
            throws IOException {
        ByteArrayOutputStream agk = new ByteArrayOutputStream();
        if (mnc != 0) {
            writeTag(agk, 1, WIRETYPE_VARINT);
            writeVarint(agk, mnc);
        }
        if (mcc != 0) {
            writeTag(agk, 2, WIRETYPE_VARINT);
            writeVarint(agk, mcc);
        }
        String operator = operatorName != null ? operatorName : "";
        writeTag(agk, 3, WIRETYPE_LENGTH_DELIMITED);
        byte[] opUtf = operator.getBytes(StandardCharsets.UTF_8);
        writeVarint(agk, opUtf.length);
        agk.write(opUtf, 0, opUtf.length);
        return agk.toByteArray();
    }

    /**
     * Heuristic: watch {@code COMMAND} with {@code GET_CONNECTION_INFO} (5) in {@code zzagq}.
     */
    public static boolean payloadLooksLikeGetConnectionInfo(byte[] payload) {
        if (payload == null || payload.length < 4) return false;
        for (int i = 0; i < payload.length - 1; i++) {
            if (payload[i] == 0x08 && (payload[i + 1] & 0xFF) == 0x05) {
                return true;
            }
        }
        return false;
    }

    private static final int WIRETYPE_VARINT = 0;
    private static final int WIRETYPE_LENGTH_DELIMITED = 2;

    static void writeTag(ByteArrayOutputStream out, int fieldNumber, int wireType)
            throws IOException {
        writeVarint(out, (fieldNumber << 3) | wireType);
    }

    static void writeVarint(ByteArrayOutputStream out, int value) throws IOException {
        long v = value & 0xFFFFFFFFL;
        while ((v & ~0x7FL) != 0) {
            out.write((int) ((v & 0x7F) | 0x80));
            v >>>= 7;
        }
        out.write((int) v);
    }
}