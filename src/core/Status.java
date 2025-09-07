package core;

public enum Status {
    TODO {
        @Override
        public String compareString(){
            return "Todo";
        }
    },
    INPROGRESS {
        @Override
        public String compareString(){
            return "In-progress";
        }
    },
    DONE {
        @Override
        public String compareString(){
            return "Done";
        }
    };

    public abstract String compareString();
}
