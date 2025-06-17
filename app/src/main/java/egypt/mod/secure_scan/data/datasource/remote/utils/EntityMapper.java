package egypt.mod.secure_scan.data.datasource.remote.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import egypt.mod.secure_scan.data.datasource.local.db.entity.LocationAction;
import egypt.mod.secure_scan.domain.model.LocationActionItem;

public class EntityMapper {
    public static List<Location> mapToLocationsEntity(List<LocationActionItem> responseLocations) {
        List<Location> locations = new ArrayList<>();
        for (LocationActionItem item : responseLocations) {
            locations.add(new Location(item.getId(), item.getName(), false));
        }
        return locations;
    }

    public static List<Action> mapToActionEntity(Map<Long, String> actionsMap) {
        List<Action> actions = new ArrayList<>();
        for (Map.Entry<Long, String> entry : actionsMap.entrySet()) {
            actions.add(new Action(entry.getKey(), entry.getValue()));
        }
        return actions;
    }

    public static List<LocationAction> mapToLocationActionEntity(List<LocationActionItem> responseLocations) {
        List<LocationAction> result = new ArrayList<>();
        for (LocationActionItem location : responseLocations) {
            for (Long actionId : location.getActions()) {
                result.add(new LocationAction(location.getId(), actionId));
            }
        }
        return result;
    }
}
