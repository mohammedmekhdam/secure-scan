package egypt.mod.secure_scan.data.datasource.remote.datasource;

import egypt.mod.secure_scan.domain.model.FetchVisitorDataRequest;
import egypt.mod.secure_scan.domain.model.FetchVisitorDataResponse;
import io.reactivex.Single;

public interface ScanDataSource {

    Single<FetchVisitorDataResponse> fetchData(FetchVisitorDataRequest request);
}
