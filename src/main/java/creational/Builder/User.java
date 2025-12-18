package creational.Builder;

public class User {
    private final String name;
    private final int id;
    private final boolean active;

    private User(Builder b){
        this.name = b.name;
        this.id = b.id;
        this.active = b.active;
    }

    public String getName(){
        return this.name;
    }
    public int getId(){
        return this.id;
    }
    public boolean isActive(){
        return this.active;
    }

    public static Builder builder(){
        return new Builder();
    }

    public static class Builder{
        private String name;
        private int id;
        private boolean active;
        public Builder name(String name){
            this.name = name;
            return this;
        }
        public Builder id(int id){
            this.id = id;
            return this;
        }
        public Builder active(boolean active){
            this.active = active;
            return this;
        }
        public User build(){
            if(name == null) throw new IllegalStateException("Name mandatory");
            return new User(this);
        }
    }
}