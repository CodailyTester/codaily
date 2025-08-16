package dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CreateItemRequest {
    private String name;
    private int quantity;
}

@Getter @Setter
class SetQuantityRequest {
    private int quantity;
}

@Getter @Setter
class ChangeRequest {
    private int delta;
}
