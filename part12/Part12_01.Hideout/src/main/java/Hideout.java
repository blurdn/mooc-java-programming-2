public class Hideout<T> {
    private T hiddenObject;

    public void putIntoHideout(T toHide) {
        hiddenObject = toHide;
    }

    public T takeFromHideout() {
        T toTake = hiddenObject;
        hiddenObject = null;

        return toTake;
    }

    public boolean isInHideout() {
        return (hiddenObject != null);
    }
}
