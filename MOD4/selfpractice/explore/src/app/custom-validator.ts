import { AbstractControl, ValidationErrors } from "@angular/forms";

export function nonWhiteSpace(ctrl: AbstractControl){
    if (ctrl.value.trim().length > 0) {
        return null;
    }
    return {nonWhiteSpace: true} as ValidationErrors
}