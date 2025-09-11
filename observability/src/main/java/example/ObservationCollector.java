package example;

import io.micrometer.observation.Observation.Context;
import io.micrometer.observation.ObservationHandler;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ObservationCollector implements ObservationHandler {

    private List<Context> starts = new ArrayList<>();

    @Override
    public boolean supportsContext(Context context) {
        return true;
    }

    @Override
    public void onStart(Context context) {
        this.starts.add(context);
    }

    public List<Context> getStarts() {
        return this.starts;
    }

}
