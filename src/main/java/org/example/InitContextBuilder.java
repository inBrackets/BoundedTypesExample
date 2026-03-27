package org.example;

public abstract class InitContextBuilder <C extends InitContext, B extends InitContextBuilder<C, B>>{

    // Abstract method to build the context object
    public abstract C build();

    // Helper method to return the builder type for fluent chaining
    protected abstract B self();
}
