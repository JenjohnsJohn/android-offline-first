package dev.jen.offlinefirst;

final class Model {
    final int created, sent;
    Model(int created,int sent) {
        if (sent < 0 || created < sent) throw new IllegalArgumentException();
        this.created=created;
        this.sent=sent;
    }
    Model record() { return new Model(Math.addExact(created,1),sent); }
    Model ack(int sequence) {
        if (sequence > sent+1 || sequence > created) throw new IllegalArgumentException();
        return new Model(created,Math.max(sent,sequence));
    }
    int pending() { return created-sent; }
}
