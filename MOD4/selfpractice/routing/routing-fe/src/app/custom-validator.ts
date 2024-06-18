import { AbstractControl, ValidationErrors } from "@angular/forms";

export function sgPhoneNumber(ctrl: AbstractControl) {
    const value = ctrl.value?.toString() || ''
    const isValid = /^[89]\d{7,}$/.test(value);
    return isValid ? null : { sgPhoneNumber: true };
}

export function inFuture(ctrl: AbstractControl){
    let today: Date = new Date();
    if (new Date(ctrl.value) <= new Date()) {
        return { inFuture: true } as ValidationErrors
    }
    return null;
}