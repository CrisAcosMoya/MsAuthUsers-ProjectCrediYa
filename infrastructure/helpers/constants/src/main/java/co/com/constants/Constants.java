package co.com.constants;

public final class Constants {
    private Constants() {}

    public static final class Messages {
        private Messages() {}
        public static final String VALIDATION_ERROR = "Error de validación";
        public static final String DUPLICATE_EMAIL = "El correo ya se encuentra registrado.";
        public static final String INTERNAL_ERROR = "Ocurrió un error inesperado.";
        public static final String CREATED_SUCCESS = "Creado correctamente";
        public static final String INVALID_BIRTHDATE_FORMAT = "El formato de 'birthDate' debe ser yyyy-MM-dd.";
        public static final String NAME_REQUIRED = "El campo 'name' es obligatorio.";
        public static final String LASTNAME_REQUIRED = "El campo 'lastName' es obligatorio.";
        public static final String EMAIL_REQUIRED = "El campo 'email' es obligatorio.";
        public static final String SALARY_REQUIRED = "El campo 'salaryBase' es obligatorio.";
        public static final String SALARY_RANGE = "El campo 'salaryBase' debe estar entre 0 y 15000000.";
        public static final String EMAIL_INVALID = "El formato de 'email' no es válido.";
    }

    public static final class ErrorCodes {
        private ErrorCodes() {}
        public static final String VALIDATION = "VALIDATION_ERROR";
        public static final String DUPLICATE_EMAIL = "DUPLICATE_EMAIL";
        public static final String INTERNAL = "INTERNAL_ERROR";
    }

    public static final class Regex {
        private Regex() {}
        public static final String EMAIL = "^[\\w-.]+@[\\w-]+\\.[a-zA-Z]{2,}$";
    }
}
