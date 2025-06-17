package egypt.mod.secure_scan.data.datasource.remote.datasource;

import egypt.mod.secure_scan.domain.model.UpdateVisitorDataRequest;
import egypt.mod.secure_scan.domain.model.UpdateVisitorDataResponse;
import io.reactivex.Single;

public interface UpdateDataSource {

    Single<UpdateVisitorDataResponse> updateData(UpdateVisitorDataRequest request);
}
