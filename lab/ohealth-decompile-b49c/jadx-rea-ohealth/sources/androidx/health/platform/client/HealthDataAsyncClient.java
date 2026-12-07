package androidx.health.platform.client;

import androidx.health.platform.client.proto.DataProto;
import androidx.health.platform.client.proto.PermissionProto;
import androidx.health.platform.client.proto.RequestProto;
import androidx.health.platform.client.proto.ResponseProto;
import com.oplus.aiunit.vision.dwa;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b\u0012\u0010\u0011J1\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\fH&¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\u000e\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u000e\u001a\u00020\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00052\u0006\u0010\u000e\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00052\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00052\u0006\u0010#\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00052\u0006\u0010#\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00052\u0006\u0010#\u001a\u00020/H&¢\u0006\u0004\b1\u00102J\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002000\u00052\u0006\u0010#\u001a\u000203H&¢\u0006\u0004\b4\u00105ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00066À\u0006\u0001"}, d2 = {"Landroidx/health/platform/client/HealthDataAsyncClient;", "", "", "Landroidx/health/platform/client/proto/PermissionProto$Permission;", "permissions", "Lcom/oplus/aiunit/vision/dwa;", "getGrantedPermissions", "(Ljava/util/Set;)Lcom/oplus/aiunit/vision/dwa;", "filterGrantedPermissions", "", "revokeAllPermissions", "()Lcom/oplus/aiunit/vision/dwa;", "", "Landroidx/health/platform/client/proto/DataProto$DataPoint;", "dataCollection", "", "insertData", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/dwa;", "updateData", "Landroidx/health/platform/client/proto/RequestProto$DataTypeIdPair;", "uidsCollection", "clientIdsCollection", "deleteData", "(Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/health/platform/client/proto/RequestProto$DeleteDataRangeRequest;", "deleteDataRange", "(Landroidx/health/platform/client/proto/RequestProto$DeleteDataRangeRequest;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/health/platform/client/proto/RequestProto$ReadDataRequest;", "readData", "(Landroidx/health/platform/client/proto/RequestProto$ReadDataRequest;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/health/platform/client/proto/RequestProto$ReadDataRangeRequest;", "Landroidx/health/platform/client/proto/ResponseProto$ReadDataRangeResponse;", "readDataRange", "(Landroidx/health/platform/client/proto/RequestProto$ReadDataRangeRequest;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/health/platform/client/proto/RequestProto$AggregateDataRequest;", "request", "Landroidx/health/platform/client/proto/ResponseProto$AggregateDataResponse;", "aggregate", "(Landroidx/health/platform/client/proto/RequestProto$AggregateDataRequest;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/health/platform/client/proto/RequestProto$GetChangesTokenRequest;", "Landroidx/health/platform/client/proto/ResponseProto$GetChangesTokenResponse;", "getChangesToken", "(Landroidx/health/platform/client/proto/RequestProto$GetChangesTokenRequest;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/health/platform/client/proto/RequestProto$GetChangesRequest;", "Landroidx/health/platform/client/proto/ResponseProto$GetChangesResponse;", "getChanges", "(Landroidx/health/platform/client/proto/RequestProto$GetChangesRequest;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/health/platform/client/proto/RequestProto$RegisterForDataNotificationsRequest;", "Ljava/lang/Void;", "registerForDataNotifications", "(Landroidx/health/platform/client/proto/RequestProto$RegisterForDataNotificationsRequest;)Lcom/oplus/aiunit/vision/dwa;", "Landroidx/health/platform/client/proto/RequestProto$UnregisterFromDataNotificationsRequest;", "unregisterFromDataNotifications", "(Landroidx/health/platform/client/proto/RequestProto$UnregisterFromDataNotificationsRequest;)Lcom/oplus/aiunit/vision/dwa;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface HealthDataAsyncClient {
    @NotNull
    dwa<ResponseProto.AggregateDataResponse> aggregate(@NotNull RequestProto.AggregateDataRequest request);

    @NotNull
    dwa<Unit> deleteData(@NotNull List<RequestProto.DataTypeIdPair> uidsCollection, @NotNull List<RequestProto.DataTypeIdPair> clientIdsCollection);

    @NotNull
    dwa<Unit> deleteDataRange(@NotNull RequestProto.DeleteDataRangeRequest dataCollection);

    @NotNull
    dwa<Set<PermissionProto.Permission>> filterGrantedPermissions(@NotNull Set<PermissionProto.Permission> permissions);

    @NotNull
    dwa<ResponseProto.GetChangesResponse> getChanges(@NotNull RequestProto.GetChangesRequest request);

    @NotNull
    dwa<ResponseProto.GetChangesTokenResponse> getChangesToken(@NotNull RequestProto.GetChangesTokenRequest request);

    @NotNull
    dwa<Set<PermissionProto.Permission>> getGrantedPermissions(@NotNull Set<PermissionProto.Permission> permissions);

    @NotNull
    dwa<List<String>> insertData(@NotNull List<DataProto.DataPoint> dataCollection);

    @NotNull
    dwa<DataProto.DataPoint> readData(@NotNull RequestProto.ReadDataRequest dataCollection);

    @NotNull
    dwa<ResponseProto.ReadDataRangeResponse> readDataRange(@NotNull RequestProto.ReadDataRangeRequest dataCollection);

    @NotNull
    dwa<Void> registerForDataNotifications(@NotNull RequestProto.RegisterForDataNotificationsRequest request);

    @NotNull
    dwa<Unit> revokeAllPermissions();

    @NotNull
    dwa<Void> unregisterFromDataNotifications(@NotNull RequestProto.UnregisterFromDataNotificationsRequest request);

    @NotNull
    dwa<Unit> updateData(@NotNull List<DataProto.DataPoint> dataCollection);
}
