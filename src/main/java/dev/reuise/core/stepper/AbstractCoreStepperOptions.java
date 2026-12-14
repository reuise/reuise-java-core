package dev.reuise.core.stepper;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.option.ComponentOption;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
public abstract class AbstractCoreStepperOptions<S extends AbstractCoreStepperOptions<S>> implements CoreStepperOptions , CoreComponentOptions {
    private List<Object> stepData;

    private Function<Object, CoreStepperStep> stepDataMapper;

    protected AbstractCoreStepperOptions() {
    }

    public <O extends CoreComponentOptions> void initialize(O options) {
    }

    public boolean onPreInitialize() {
        setDefaultOrientation("horizontal");
        setSteps(new ArrayList<>());
        return true;
    }

    public void onInitialize() {
    }

    @Override
    public String getOrientation() {
        return ((String) (getOptionValue("orientation")));
    }

    @Override
    public ComponentOption<String> getOrientationOption() {
        return ((ComponentOption<String>) (getOption("orientation")));
    }

    @Override
    public S setOrientation(String orientation) {
        setOption("orientation", orientation, true);
        return self();
    }

    private void setDefaultOrientation(String orientation) {
        setDefaultOption("orientation", orientation, true);
    }

    @Override
    public List<CoreStepperStep> getSteps() {
        return ((List<CoreStepperStep>) (getOptionValue("steps")));
    }

    @Override
    public ComponentOption<List<CoreStepperStep>> getStepsOption() {
        return ((ComponentOption<List<CoreStepperStep>>) (getOption("steps")));
    }

    @Override
    public S setSteps(List<CoreStepperStep> steps) {
        setOption("steps", steps, true);
        return self();
    }

    @Override
    public S addStep(CoreStepperStep step) {
        List<CoreStepperStep> list = getSteps();
        if (list == null) // CREATEIFNOTEXISTS!!
        {
            list = new ArrayList();
            setSteps(list);
        }
        list.add(step);
        return self();
    }

    @Override
    public S removeStep(CoreStepperStep step) {
        List<CoreStepperStep> list = getSteps();
        if (list == null)
            return self();

        list.remove(step);
        return self();
    }

    @Override
    public S clearSteps() {
        List<CoreStepperStep> list = getSteps();
        if (list == null)
            return self();

        list.clear();
        return self();
    }

    public List<Object> getStepData() {
        return stepData;
    }

    public Function<Object, CoreStepperStep> getStepDataMapper() {
        return stepDataMapper;
    }

    @Override
    public <T> S setSteps(List<T> data, Function<T, CoreStepperStep> mapper) {
        this.stepData = ((List<Object>) (data));
        this.stepDataMapper = ((Function<Object, CoreStepperStep>) (mapper));
        return self();
    }

    private void setDefaultSteps(List<CoreStepperStep> steps) {
        setDefaultOption("steps", steps, true);
    }

    protected abstract S self();
}
