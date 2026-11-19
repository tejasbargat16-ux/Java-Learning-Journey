/**
 * Enum with a constant-specific body and a common method.
 *
 * Every constant implements prepare(), so behaviour can differ per constant
 * without a switch statement.
 */
public enum DrinkType {
    ESPRESSO {
        @Override
        public String prepare() {
            return "Pulling a 30ml espresso shot";
        }

        @Override
        public boolean isCaffeinated() {
            return true;
        }
    },
    LATTE {
        @Override
        public String prepare() {
            return "Espresso + steamed milk + foam";
        }
    },
    COLD_BREW {
        @Override
        public String prepare() {
            return "Steeping coarse grounds for 12 hours";
        }
    },
    HOT_CHOCOLATE {
        @Override
        public String prepare() {
            return "Melting cocoa with hot milk";
        }

        @Override
        public boolean isCaffeinated() {
            return false;
        }
    };

    public abstract String prepare();

    public boolean isCaffeinated() {
        return true;
    }

    public String formattedName() {
        String n = name().replace('_', ' ').toLowerCase();
        return Character.toUpperCase(n.charAt(0)) + n.substring(1);
    }
}
