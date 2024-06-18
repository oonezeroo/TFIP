import { AbstractControl, ValidationErrors } from "@angular/forms";

export function cannotBePast(ctrl: AbstractControl){
    let today: Date = new Date()
    if (new Date(ctrl.value) < new Date())
        return { cannotBePast: true } as ValidationErrors
    return null
}



