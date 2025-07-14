package egypt.mod.secure_scan.data.datasource.remote.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import egypt.mod.secure_scan.data.datasource.local.db.entity.LocationAction;
import egypt.mod.secure_scan.domain.model.LocationActionItem;

/**
 * Utility class for mapping between domain models and database entities.
 */
public final class EntityMapper {

    // Private constructor to prevent instantiation
    private EntityMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Maps a list of LocationActionItem to a list of Location entities.
     *
     * @param responseLocations the list of LocationActionItem objects
     * @return a list of Location entities
     */
    public static List<Location> mapToLocationsEntity(List<LocationActionItem> responseLocations) {
        List<Location> locations = new ArrayList<>();
        if (responseLocations == null) return locations;
        for (LocationActionItem item : responseLocations) {
            if (item != null) {
                locations.add(new Location(item.getId(), item.getName(), false));
            }
        }
        return locations;
    }

    /**
     * Maps a map of action IDs and names to a list of Action entities.
     *
     * @param actionsMap the map of action IDs to names
     * @return a list of Action entities
     */
    public static List<Action> mapToActionEntity(Map<Long, String> actionsMap) {
        List<Action> actions = new ArrayList<>();
        if (actionsMap == null) return actions;
        for (Map.Entry<Long, String> entry : actionsMap.entrySet()) {
            if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                actions.add(new Action(entry.getKey(), entry.getValue()));
            }
        }
        return actions;
    }

    /**
     * Maps a list of LocationActionItem to a list of LocationAction entities.
     *
     * @param responseLocations the list of LocationActionItem objects
     * @return a list of LocationAction entities
     */
    public static List<LocationAction> mapToLocationActionEntity(List<LocationActionItem> responseLocations) {
        List<LocationAction> result = new ArrayList<>();
        if (responseLocations == null) return result;
        for (LocationActionItem location : responseLocations) {
            if (location != null && location.getACTIONS() != null) {
                for (Long actionId : location.getACTIONS()) {
                    if (actionId != null) {
                        result.add(new LocationAction(location.getId(), actionId));
                    }
                }
            }
        }
        return result;
    }
}
